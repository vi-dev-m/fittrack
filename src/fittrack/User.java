package fittrack;

public class User {
    private String name;
    private int age;
    private double weight;
    private double height;
    private String goal;

    public User(String name, int age, double height, double weight, String goal) {
        this.name = name;
        this.age = age;
        this.height = height;
        this.weight = weight;
        this.goal = goal;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public String getName() {
        return name;
    }

    public String getGoal() {
        return goal;
    }

    public int getAge() {
        return age;
    }

    public double getHeight() {
        return height;
    }
}
