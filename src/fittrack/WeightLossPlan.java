package fittrack;

public class WeightLossPlan extends FitnessPlan {
    @Override
    public void showWorkout() {
        System.out.println("\n Workout Plan for Weight Loss:");
        System.out.println("- Cardio 5 times a week");
        System.out.println("- Focus on calorie burning and endurance");
    }

    @Override
    public void showDiet() {
        System.out.println("\n Diet Plan for Weight Loss:");
        System.out.println("- Calorie deficit of 500 kcal/day");
        System.out.println("- Lean protein, lots of veggies, low carbs");
        System.out.println("- Drink plenty of water and avoid sugar");
    }
}
