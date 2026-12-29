/*
 * ============================================================
 * 13. THIS & SUPER
 * ============================================================
 * - this    : refers to the CURRENT object.
 * - this()  : calls another constructor in the SAME class.
 * - super   : refers to the immediate PARENT class object.
 * - super() : calls a constructor in the immediate PARENT class.
 *
 * Shared rule:
 *   "this" and "super" CANNOT be used inside static methods or
 *   static blocks because no current object exists there.
 */

class Vehicle {
    String brand;
    int maxSpeed = 120;

    // --------------------------------------------------------
    // 2. this() (Constructor Chaining in the Same Class)
    // --------------------------------------------------------
    // - Calls another overloaded constructor of the same class
    //   to reuse initialisation logic and avoid duplicate code.
    // - Must be the FIRST statement in a constructor.
    // - Cannot be used with super() in the same constructor.
    // - Must never form a loop (A calls B, B calls A -> error).
    Vehicle() {
        this("Generic Vehicle"); // Calls Vehicle(String)
        System.out.println("[Vehicle()] No-arg constructor finished");
    }

    Vehicle(String brand) {
        this.brand = brand;
        System.out.println("[Vehicle(String)] Brand set to " + this.brand);
    }

    void start() {
        System.out.println(brand + " vehicle engine started.");
    }
}

class Bike extends Vehicle {
    Bike() {
        // ----------------------------------------------------
        // 4a. IMPLICIT super()
        // ----------------------------------------------------
        // - If you write NEITHER this() NOR super(), Java
        //   automatically inserts super() as the first line.
        // - Note: if the parent has NO no-arg constructor,
        //   leaving this out causes a compile error.
        System.out.println("[Bike()] Child constructor ran after hidden super()");
    }
}

class Car extends Vehicle {
    int maxSpeed = 180; // Shadows Vehicle's maxSpeed field
    String colour;

    // Chains: Car() -> Car(String) -> Car(String, String) -> Vehicle(String)
    Car() {
        this("White"); // Must be first line
        System.out.println("[Car()] No-arg constructor finished");
    }

    Car(String colour) {
        this("Tata Nexon", colour); // Must be first line
        System.out.println("[Car(String)] Colour set to " + this.colour);
    }

    // --------------------------------------------------------
    // 4b. EXPLICIT super() (Calling a Parent Constructor)
    // --------------------------------------------------------
    // - Invokes a specific constructor of the immediate parent.
    // - Ensures parent fields are initialised before child code runs.
    // - Must be the FIRST statement in a constructor.
    // - Cannot coexist with this() in the same constructor.
    Car(String brand, String colour) {
        super(brand); // Explicitly calls Vehicle(String)

        // ----------------------------------------------------
        // 1. this KEYWORD (Current Object Reference)
        // ----------------------------------------------------
        // 4 main uses:
        //   a) Resolve shadowing when parameter name == field name
        //   b) Call another method on the current object
        //   c) Pass the current object as a method argument
        //   d) Return the current object (for method chaining)
        this.colour = colour; // (a) Field vs parameter
        System.out.println("[Car(String, String)] Ready: " + this.colour + " " + this.brand);
    }

    // --------------------------------------------------------
    // 3. super KEYWORD (Immediate Parent Reference)
    // --------------------------------------------------------
    // - Accesses a parent class field hidden (shadowed) by a
    //   child class field of the same name.
    // - Calls a parent class method that the child overrode.
    // - Only reaches the immediate parent (no super.super).
    void showSpecs(int maxSpeed) {
        System.out.println("Local parameter maxSpeed : " + maxSpeed + " km/h");
        System.out.println("Child field (this)       : " + this.maxSpeed + " km/h");
        System.out.println("Parent field (super)     : " + super.maxSpeed + " km/h");
    }

    // Calling the overridden parent method with super.method()
    @Override
    void start() {
        super.start(); // Runs Vehicle's start() first
        System.out.println(this.colour + " " + this.brand + " AC & dashboard ON.");
    }

    // (c) Passing the current object using "this"
    void register() {
        Showroom.registerCar(this);
    }

    // (d) Returning the current object using "this" (method chaining)
    Car setColour(String colour) {
        this.colour = colour;
        return this;
    }

    Car setMaxSpeed(int maxSpeed) {
        this.maxSpeed = maxSpeed;
        return this;
    }

    // (b) Calling another method of the same object using "this"
    void testDrive() {
        this.start();
        System.out.println(this.brand + " test drive running at up to " + this.maxSpeed + " km/h.");
    }
}

class Showroom {
    static void registerCar(Car c) {
        System.out.println("Registered: " + c.colour + " " + c.brand);
    }
}

public class ThisAndSuper {
    public static void main(String[] args) {
        System.out.println("--- 1. Constructor chaining with this() and super() ---");
        Car car1 = new Car();

        System.out.println("\n--- 2. Direct super() via parameterized constructor ---");
        Car car2 = new Car("Maruti Swift", "Red");

        System.out.println("\n--- 3. Shadowing: local vs this vs super ---");
        car1.showSpecs(100);

        System.out.println("\n--- 4. Overridden method calling super.start() ---");
        car1.start();

        System.out.println("\n--- 5. Passing 'this' to another method ---");
        car2.register();

        System.out.println("\n--- 6. Returning 'this' (method chaining) ---");
        car2.setColour("Blue").setMaxSpeed(190).testDrive();

        System.out.println("\n--- 7. Implicit super() call in Bike ---");
        Bike b = new Bike();
        b.start();
    }
}

/*
 * ============================================================
 * EXPECTED OUTPUT
 * ============================================================
 * --- 1. Constructor chaining with this() and super() ---
 * [Vehicle(String)] Brand set to Tata Nexon
 * [Car(String, String)] Ready: White Tata Nexon
 * [Car(String)] Colour set to White
 * [Car()] No-arg constructor finished
 *
 * --- 2. Direct super() via parameterized constructor ---
 * [Vehicle(String)] Brand set to Maruti Swift
 * [Car(String, String)] Ready: Red Maruti Swift
 *
 * --- 3. Shadowing: local vs this vs super ---
 * Local parameter maxSpeed : 100 km/h
 * Child field (this)       : 180 km/h
 * Parent field (super)     : 120 km/h
 *
 * --- 4. Overridden method calling super.start() ---
 * Tata Nexon vehicle engine started.
 * White Tata Nexon AC & dashboard ON.
 *
 * --- 5. Passing 'this' to another method ---
 * Registered: Red Maruti Swift
 *
 * --- 6. Returning 'this' (method chaining) ---
 * Maruti Swift vehicle engine started.
 * Blue Maruti Swift AC & dashboard ON.
 * Maruti Swift test drive running at up to 190 km/h.
 *
 * --- 7. Implicit super() call in Bike ---
 * [Vehicle(String)] Brand set to Generic Vehicle
 * [Vehicle()] No-arg constructor finished
 * [Bike()] Child constructor ran after hidden super()
 * Generic Vehicle vehicle engine started.
 */