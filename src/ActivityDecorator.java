// Abstract Decorator
abstract class ActivityDecorator implements Activity {
    protected Activity decoratedActivity;

    public ActivityDecorator(Activity activity) {
        this.decoratedActivity = activity;
    }

    @Override
    public void start() {
        decoratedActivity.start();
    }

    @Override
    public float getCaloriesBurned() {
        return decoratedActivity.getCaloriesBurned();
    }
}
