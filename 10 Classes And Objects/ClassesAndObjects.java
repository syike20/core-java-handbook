/*
 * ============================================================
 * 10. CLASSES & OBJECTS
 * ============================================================
 */

// ------------------------------------------------------------
// 1. CLASS
// ------------------------------------------------------------
// - A blueprint (template) used to create objects.
// - A user-defined data type that bundles data (fields) and
//   actions (methods) into one unit.
// - Logical entity: defining a class allocates NO memory for
//   instance fields until an object is created.
// - Reusable: one class can create any number of objects.
class Car {

    // --------------------------------------------------------
    // 2. FIELDS (Variables inside a class)
    // --------------------------------------------------------
    // - Store an object's state (data), declared outside methods.
    // - Instance fields: each object gets its own separate copy.
    // - Unassigned fields get default values (null, 0, false, etc.).
    String brand;   // Default: null
    String colour;  // Default: null
    int speed;      // Default: 0

    // - Static field: ONE shared copy belonging to the class itself;
    //   updating it affects every object of this class.
    static int speedLimit = 100;

    // --------------------------------------------------------
    // 3. METHODS (Functions inside a class)
    // --------------------------------------------------------
    // - Define an object's behaviour (actions).
    // - Can read, modify, or return values using the object's fields.
    // - Written once in the class and reused by every object.
    // - Syntax: returnType methodName(parameters) { body }

    // Modifies the object's state (field value)
    void accelerate(int increase) {
        speed = speed + increase;
        System.out.println(brand + " accelerated to " + speed + " km/h.");
    }

    // Reads and prints the object's current state
    void showDetails() {
        System.out.println(colour + " " + brand + " | Speed: " + speed + " km/h | Limit: " + speedLimit + " km/h");
    }

    // Computes and returns a value
    boolean isMoving() {
        return speed > 0;
    }
}

public class ClassesAndObjects {
    public static void main(String[] args) {

        // ----------------------------------------------------
        // 4. OBJECT CREATION
        // ----------------------------------------------------
        // Syntax: ClassName referenceName = new ClassName();
        //
        // Happens in 3 steps:
        //   a) Declaration    : "Car car1" creates a reference variable
        //                       (does not create an object yet).
        //   b) Instantiation  : "new" allocates memory on the heap.
        //   c) Initialization : "Car()" calls the default constructor
        //                       (auto-provided when none is written) to
        //                       initialise fields to default values.

        Car car1;          // (a) Declaration only
        car1 = new Car();  // (b) Instantiation + (c) Initialization

        // Standard one-line form (combines all 3 steps):
        Car car2 = new Car();

        // ----------------------------------------------------
        // 5. OBJECTS
        // ----------------------------------------------------
        // - A real, concrete instance created from a class.
        // - Occupies actual memory and has 3 key properties:
        //     1. State     : values held in its fields
        //     2. Behaviour : actions performed by its methods
        //     3. Identity  : a unique memory address/reference
        // - Independent: changing car1 does NOT change car2's fields.
        // - Access fields and methods with the dot operator (.).

        // Setting state (fields) for car1
        car1.brand = "Tata Nexon";
        car1.colour = "Blue";
        car1.speed = 40;

        // Setting independent state for car2
        car2.brand = "Maruti Swift";
        car2.colour = "Red";
        // car2.speed stays at its default value: 0

        // Calling behaviour (methods) on car1 and car2
        car1.showDetails();
        car1.accelerate(20);
        System.out.println("Is car1 moving? " + car1.isMoving());

        car2.showDetails();
        System.out.println("Is car2 moving? " + car2.isMoving());

        // Identity check: two objects have distinct references
        System.out.println("car1 and car2 are same object? " + (car1 == car2));

        // Static field check: shared across all objects
        Car.speedLimit = 120;
        System.out.println("After updating static field Car.speedLimit:");
        car1.showDetails();
        car2.showDetails();
    }
}

/*
 * ============================================================
 * EXPECTED OUTPUT
 * ============================================================
 * Blue Tata Nexon | Speed: 40 km/h | Limit: 100 km/h
 * Tata Nexon accelerated to 60 km/h.
 * Is car1 moving? true
 * Red Maruti Swift | Speed: 0 km/h | Limit: 100 km/h
 * Is car2 moving? false
 * car1 and car2 are same object? false
 * After updating static field Car.speedLimit:
 * Blue Tata Nexon | Speed: 60 km/h | Limit: 120 km/h
 * Red Maruti Swift | Speed: 0 km/h | Limit: 120 km/h
 */