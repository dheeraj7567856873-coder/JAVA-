public class ObjectAndClass {
    int noOfWheels;
    String color;
    float maxspeed;
    float currentFuelInLiters;
    int noOfSeats;

    ObjectAndClass(String color) {
        noOfWheels = 4;
        this.color = color;
        maxspeed = 200;
        currentFuelInLiters = 5.0f;
        noOfSeats = 12;

    }

    public void Start() {
        if (currentFuelInLiters == 0) {
            System.out.println("  \ncar is out of if fuel,cannot start");
        } else if (currentFuelInLiters > 3) {
            System.out.println("  \ncar is in reserved mode,please refuel:   \n");
        } else {
            System.out.println("  \ncar is started....bruhhhhh....  \n");
        }
    }

    public void drive() {
        System.out.println("\n........car is driving..........\n");
        currentFuelInLiters--;
    }

    public void addFuel(float fuel) {
        currentFuelInLiters += fuel;
    }

    public float getCurrentFuelLevel() {
        return currentFuelInLiters;
    }
}

class ObjectDriver {
    public static void main(String[] args) {
        ObjectAndClass mycar = new ObjectAndClass("GREEN");
        mycar.Start();
        mycar.drive();
        mycar.addFuel(6);
        mycar.getCurrentFuelLevel();
        System.out.println("CURRENT FUEL IS= " + mycar.getCurrentFuelLevel());
        System.out.println("\n\nCOLOR OF CAR IS=" + mycar.color);

    }
}
