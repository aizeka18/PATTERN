// Main class for testing
public class FitnessTrackerDemo {
    public static void main(String[] args) {
        FitnessAppFacade fitnessApp = new FitnessAppFacade();

        fitnessApp.trackRunningWithHeartRateAndGPS();
        fitnessApp.trackCyclingWithGPS();
    }
}