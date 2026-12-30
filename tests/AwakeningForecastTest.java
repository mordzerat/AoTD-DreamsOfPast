package data.scripts.events;

/** Run with java -ea. No running game or xCORE installation is needed. */
public final class AwakeningForecastTest {
    public static void main(String[] args) {
        for (int target : new int[]{10_000_000, 100_000_000}) {
            for (int size = 3; size <= 8; size++) {
                for (int count : new int[]{0, 9_999, 21_394, target - 3}) {
                    check(count, size, target);
                }
            }
        }
        AwakeningForecast forecast = new AwakeningForecast();
        forecast.prepare(0, 3, 10_000_000);
        assert forecast.get(0, 3, 10_000_000) == null;
        assert AwakeningForecast.monthly(0, 3, 10_000_000) == 6_000;
        forecast.cancel();
    }

    private static void check(int count, int size, int target) {
        var days = AwakeningForecast.calculate(new AwakeningForecast.State(count, size, target));
        int left = days.size();
        while (count < target) {
            var estimate = days.get(new AwakeningForecast.State(count, size, target));
            assert estimate.daysLeft() == left--;
            assert estimate.monthly() == originalMonth(count, size, target);
            size = Math.max(size, digits(count));
            count += (int) (2 * (float) Math.pow(10, size - 1));
            size = Math.max(size, digits(count));
        }
        assert left == 0;
    }

    private static int originalMonth(int count, int size, int target) {
        int total = count;
        int gain = 0;
        size = Math.max(size, digits(count));
        for (int day = 0; day < 30; day++) {
            float rate = (int) (2 * (float) Math.pow(10, size - 1));
            gain += rate;
            total += rate;
            size = Math.max(size, digits(total));
        }
        return count + gain >= target ? target - count : gain;
    }

    private static int digits(int n) {
        return n <= 0 ? 1 : Integer.toString(n).length() - 1;
    }
}
