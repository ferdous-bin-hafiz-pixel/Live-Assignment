class Vehicle {

    // Taking two variables
    public String brand;
    public String color;

    // Constructor
    public Vehicle(String brand, String color) {
        this.brand = brand;
        this.color = color;
    }

    // Method
    public void drive() {
        System.out.println("Brand = " + brand + ", Color = " + color);
    }
}

class IT24005 {

    public static void main(String[] args) {

       // command line input
        Vehicle v = new Vehicle(args[0], args[1]);

        // Correct method call
        v.drive();
    }
}