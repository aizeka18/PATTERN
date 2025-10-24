// Facade
class FitnessAppFacade {

    public void trackRunningWithHeartRateAndGPS() {
        float baseCalories = 300f;
        float distance = 5.2f;
        int avgHeartRate = 140;

        Activity run = new BasicActivity("Running", baseCalories);
        run = new HeartRateDecorator(run, avgHeartRate);
        run = new GPSTrackingDecorator(run, distance);
        run.start();

        System.out.println("Total calories burned: " + run.getCaloriesBurned() + "\n");
    }

    public void trackCyclingWithGPS() {
        float baseCalories = 250f;
        float distance = 10f;

        Activity cycling = new BasicActivity("Cycling", baseCalories);
        cycling = new GPSTrackingDecorator(cycling, distance);
        cycling.start();

        System.out.println("Total calories burned: " + cycling.getCaloriesBurned() + "\n");
    }
}