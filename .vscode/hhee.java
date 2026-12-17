class car {

    String color;
    String model;
    int speed;

    // Constructor
    public car(String color, String model) {
        this.color = color;
        this.model = model;
        this.speed = 0;
    }

    // Accelerate Method
    public void accelerate() {
        speed += 10;
    }

    // Display Speed
    public void displaySpeed() {
        System.out.println(model + " Speed: " + speed + " km/h");
    }
}
public class hhee{
    public static void main(String[] args) {

        // Create multiple objects
        car car1 = new car("Red", "BMW");
        car car2 = new car("Black", "Toyota");
        car car3 = new car("White", "Mercedes");

        // Accelerate some cars
        car1.accelerate();
        car1.accelerate();

        car2.accelerate();

        // Print current speed
        car1.displaySpeed();
        car2.displaySpeed();
        car3.displaySpeed();
    }
}