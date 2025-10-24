// Concrete component
class BasicActivity implements Activity {
    private String name;
    private float calories;

    public BasicActivity(String name, float calories) {
        this.name = name;
        this.calories = calories;
    }

    @Override
    public void start() {
        System.out.println("Starting " + name + " activity...");
    }

    @Override
    public float getCaloriesBurned() {
        return calories;
    }
}