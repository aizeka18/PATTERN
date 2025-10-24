class GPSTrackingDecorator extends ActivityDecorator {
    private float distance;

    public GPSTrackingDecorator(Activity activity, float distance) {
        super(activity);
        this.distance = distance;
    }

    @Override
    public void start() {
        super.start();
        System.out.println("GPS tracking enabled. Distance: " + distance + " km");
    }

    @Override
    public float getCaloriesBurned() {
        float baseCalories = super.getCaloriesBurned();
        float extraCalories = distance * 5f; // переменная для подсчета доп. калорий
        return baseCalories + extraCalories;
    }
}