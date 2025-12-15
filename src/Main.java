package fittrack;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("🏋️ Welcome to FitTrack 🏋️");
        System.out.print("Enter your Name: ");
        String name = sc.nextLine();

        System.out.print("Enter your Age: ");
        int age = sc.nextInt();

        System.out.print("Enter your Height (in cm): ");
        double height = sc.nextDouble();

        System.out.print("Enter your Weight (in kg): ");
        double weight = sc.nextDouble();
        sc.nextLine(); // consume leftover newline

        System.out.print("What is your goal (gain or lose): ");
        String goal = sc.nextLine();

        User user = new User(name, age, height, weight, goal);
        Trainer trainer = new Trainer();
        FitnessPlan plan = trainer.suggestPlan(goal);

        plan.showWorkout();
        plan.showDiet();

        double initialWeight = weight;
        double targetWeight = goal.equalsIgnoreCase("gain") ? initialWeight + 5 : initialWeight - 5;

        while (true) {
            System.out.print("\nEnter today's weight: ");
            double currentWeight = sc.nextDouble();
            user.setWeight(currentWeight);

            if (goal.equalsIgnoreCase("gain")) {
                if (currentWeight >= targetWeight) {
                    System.out.println("🎉 You gained 5 kg! Great job!");
                    break;
                } else {
                    System.out.printf("You gained %.1f kg. Keep going! %.1f kg remaining.\n",
                            currentWeight - initialWeight, targetWeight - currentWeight);
                }
            } else {
                if (currentWeight <= targetWeight) {
                    System.out.println("🎉 You lost 5 kg! Great job!");
                    break;
                } else {
                    System.out.printf("You lost %.1f kg. Keep going! %.1f kg remaining.\n",
                            initialWeight - currentWeight, currentWeight - targetWeight);
                }
            }
        }

        System.out.println("\n Thank you for choosing our program. Stay strong, " + user.getName() + "!");
        sc.close();
    }
}
