package data.scripts.events;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/** One background projection covers successive daily updates until growth deviates. */
final class AwakeningForecast {
    record State(int awakened, int size, int target) {}
    record Estimate(int monthly, int daysLeft) {}

    private Map<State, Estimate> estimates = Map.of();
    private Runnable pending;
    private long revision;

    Estimate get(int awakened, int size, int target) {
        return estimates.get(new State(awakened, size, target));
    }

    void prepare(int awakened, int size, int target) {
        if (get(awakened, size, target) != null) return;
        cancel();
        long request = revision;
        pending = Jobs.submit(new State(awakened, size, target), result -> {
            if (request != revision) return;
            pending = null;
            estimates = result;
        });
    }

    void cancel() {
        revision++;
        if (pending != null) pending.run();
        pending = null;
        estimates = Map.of();
    }

    static int rate(int size) {
        return (int) (2 * (float) Math.pow(10, size - 1));
    }

    static int populationSize(int number) {
        if (number <= 0) return 1;
        int size = 0;
        while (number >= 10) {
            number /= 10;
            size++;
        }
        return size;
    }

    static int project(int awakened, int size, int days) {
        int gain = 0;
        for (int day = 0; day < days; day++) {
            size = Math.max(size, populationSize(awakened));
            // Keep the original float rounding for the intel's monthly estimate.
            float perDay = rate(size);
            gain += perDay;
            awakened += perDay;
        }
        return gain;
    }

    static int monthly(int awakened, int size, int target) {
        int gain = project(awakened, size, 30);
        return awakened + gain >= target ? target - awakened : gain;
    }

    static Map<State, Estimate> calculate(State start) {
        int count = start.awakened();
        int size = start.size();
        List<State> days = new ArrayList<>();
        while (count < start.target()) {
            days.add(new State(count, size, start.target()));
            size = Math.max(size, populationSize(count));
            int next = count + rate(size);
            if (next <= count) return Map.of();
            count = next;
            size = Math.max(size, populationSize(count));
        }
        Map<State, Estimate> result = new HashMap<>();
        int left = days.size();
        for (State day : days) {
            result.put(day, new Estimate(monthly(day.awakened(), day.size(), day.target()), left--));
        }
        return result;
    }

    private static final class Jobs {
        static Runnable submit(State snapshot, Consumer<Map<State, Estimate>> done) {
            try {
                if (xcore.XCoreJobs.apiVersion() != 1) return null;
                return xcore.XCoreJobs.trySubmit("Cryo_but_better", () -> calculate(snapshot), done,
                        error -> done.accept(Map.of())).<Runnable>map(job -> job::cancel).orElse(null);
            } catch (NoClassDefFoundError | NoSuchMethodError unavailable) {
                return null;
            }
        }
    }
}
