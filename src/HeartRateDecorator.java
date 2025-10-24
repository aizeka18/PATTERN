// Concrete Decorators
class HeartRateDecorator extends ActivityDecorator {
    private int avgHeartRate;

    public HeartRateDecorator(Activity activity, int avgHeartRate) {
        super(activity);
        this.avgHeartRate = avgHeartRate;
    }

    @Override
    public void start() {
        super.start();
        System.out.println("Heart rate tracking enabled. Avg HR: " + avgHeartRate + " bpm");
    }
}