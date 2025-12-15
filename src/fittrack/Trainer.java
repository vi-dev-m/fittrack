package fittrack;

public class Trainer {
    public FitnessPlan suggestPlan(String goal) {
        if (goal.equalsIgnoreCase("gain")) {
            return new WeightGainPlan();
        } else {
            return new WeightLossPlan();
        }
    }
}
