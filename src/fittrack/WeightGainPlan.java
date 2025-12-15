package fittrack;

public class WeightGainPlan extends FitnessPlan {
    @Override
    public void showWorkout() {
        System.out.println("\n Workout Plan for Weight Gain:");
        System.out.println("- Heavy lifting 4–5 times a week");
        System.out.println("- Focus on compound exercises like squats, deadlifts, bench press");
        System.out.println("- Rest between sets: 60–90 seconds");
    }

    @Override
    public void showDiet() {
        System.out.println("\n Diet Plan for Weight Gain:");
        System.out.println("- Calorie surplus of 300–500 kcal/day");
        System.out.println("- High protein (chicken, eggs, paneer), carbs (rice, oats), and healthy fats");
        System.out.println("- 5–6 meals a day including protein shakes");
    }
}
