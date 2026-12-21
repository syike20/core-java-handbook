/*
 * ============================================================
 * 11. CONSTRUCTORS
 * ============================================================
 * - A special block of code that runs automatically whenever
 *   an object is created using "new".
 * - Main job: initialise an object's fields at creation time.
 *
 * Key rules:
 *   1. Must have the EXACT same name as the class.
 *   2. Has NO return type — not even "void".
 *   3. Runs automatically once per object creation.
 *   4. Cannot be static, final, or abstract.
 */

// ------------------------------------------------------------
// 1a. DEFAULT CONSTRUCTOR (Compiler-provided)
// ------------------------------------------------------------
// - If you write NO constructor at all in a class, Java
//   automatically creates a hidden no-argument default constructor.
// - It sets fields to default values (null, 0, false, etc.).
// - Important: the moment you write ANY constructor of your own,
//   Java stops generating this hidden default constructor.
class Bike {
    String brand;  // Default: null
    int cc;        // Default: 0

    // No constructor written -> Java silently adds: Bike() { }

    void showDetails() {
        System.out.println("Bike: " + brand + " | Engine: " + cc + " cc");
    }
}

class Car {
    String brand;
    String colour;
    int speed;

    // --------------------------------------------------------
    // 1b. EXPLICIT DEFAULT (NO-ARG) CONSTRUCTOR
    // --------------------------------------------------------
    // - A constructor you write yourself with NO parameters.
    // - Replaces Java's hidden default constructor.
    // - Lets you assign custom starting values instead of null / 0.
    // - Required if you still want "new Car()" to work after
    //   adding a parameterized constructor.
    Car() {
        brand = "Unknown";
        colour = "White";
        speed = 0;
        System.out.println("[No-arg constructor called]");
    }

    // --------------------------------------------------------
    // 2. PARAMETERIZED CONSTRUCTOR
    // --------------------------------------------------------
    // - Takes parameters so you can set custom values right when
    //   the object is created (no need to assign fields one by one).
    // - "this" refers to the current object — used here because
    //   the parameter names match the field names.
    Car(String brand, String colour, int speed) {
        this.brand = brand;
        this.colour = colour;
        this.speed = speed;
        System.out.println("[3-parameter constructor called]");
    }

    // --------------------------------------------------------
    // 3. CONSTRUCTOR OVERLOADING
    // --------------------------------------------------------
    // - Defining multiple constructors in the SAME class with
    //   the same name but DIFFERENT parameter lists.
    // - Parameter lists can differ by:
    //     a) Number of parameters
    //     b) Data type of parameters
    //     c) Order of parameters
    // - Changing only parameter names does NOT count as overloading.
    // - Java automatically picks the matching constructor based on
    //   the arguments passed to "new Car(...)".

    // Differs by NUMBER: 1 parameter (String)
    Car(String brand) {
        this.brand = brand;
        colour = "Silver";
        speed = 0;
        System.out.println("[1-parameter (String) constructor called]");
    }

    // Differs by DATA TYPE: 1 parameter (int instead of String)
    Car(int speed) {
        brand = "Unknown";
        colour = "Silver";
        this.speed = speed;
        System.out.println("[1-parameter (int) constructor called]");
    }

    // Differs by NUMBER: 2 parameters (String, int)
    Car(String brand, int speed) {
        this.brand = brand;
        colour = "Red";
        this.speed = speed;
        System.out.println("[2-parameter (String, int) constructor called]");
    }

    // Differs by ORDER: 2 parameters (int, String instead of String, int)
    Car(int speed, String brand) {
        this.brand = brand;
        colour = "Black";
        this.speed = speed;
        System.out.println("[2-parameter (int, String) constructor called]");
    }

    void showDetails() {
        System.out.println(colour + " " + brand + " | Speed: " + speed + " km/h");
    }
}

public class Constructors {
    public static void main(String[] args) {

        // Compiler-provided default constructor (sets null / 0)
        Bike b1 = new Bike();
        b1.showDetails();

        System.out.println();

        // Explicit no-arg constructor
        Car car1 = new Car();
        car1.showDetails();

        // Parameterized constructor (3 parameters)
        Car car2 = new Car("Tata Nexon", "Blue", 60);
        car2.showDetails();

        // Overloaded constructors (matched by arguments)
        Car car3 = new Car("Maruti Swift");
        car3.showDetails();

        Car car4 = new Car(40);
        car4.showDetails();

        Car car5 = new Car("Hyundai Creta", 50);
        car5.showDetails();

        Car car6 = new Car(80, "Mahindra Thar");
        car6.showDetails();
    }
}

/*
 * ============================================================
 * EXPECTED OUTPUT
 * ============================================================
 * Bike: null | Engine: 0 cc
 *
 * [No-arg constructor called]
 * White Unknown | Speed: 0 km/h
 * [3-parameter constructor called]
 * Blue Tata Nexon | Speed: 60 km/h
 * [1-parameter (String) constructor called]
 * Silver Maruti Swift | Speed: 0 km/h
 * [1-parameter (int) constructor called]
 * Silver Unknown | Speed: 40 km/h
 * [2-parameter (String, int) constructor called]
 * Red Hyundai Creta | Speed: 50 km/h
 * [2-parameter (int, String) constructor called]
 * Black Mahindra Thar | Speed: 80 km/h
 */