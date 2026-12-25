/*
 * ============================================================
 * 16. POLYMORPHISM
 * ============================================================
 * - Literally means "many forms": the same method name or
 *   reference behaves differently depending on the inputs or
 *   the actual object type.
 *
 * Two types in Java:
 *   1. Compile-time Polymorphism (Static / Early Binding)
 *        -> Achieved using Method Overloading.
 *        -> Compiler decides which method to call before running.
 *   2. Runtime Polymorphism (Dynamic / Late Binding)
 *        -> Achieved using Method Overriding + Dynamic Method Dispatch.
 *        -> JVM decides which method to call while running.
 */

// ------------------------------------------------------------
// 1. COMPILE-TIME POLYMORPHISM  &  2. METHOD OVERLOADING
// ------------------------------------------------------------
// - Multiple methods in the SAME class share the same name
//   but have DIFFERENT parameter lists.
// - Parameter lists can differ by:
//     a) Number of parameters
//     b) Data type of parameters
//     c) Order of parameters
// - Changing ONLY the return type or parameter names does NOT
//   count as overloading (causes a compile error).
// - Called "compile-time" because the compiler checks the
//   arguments and locks in the exact method call during compiling.
// - Can overload both instance and static methods (and constructors).
class ServiceCenter {

    // 1 parameter (String)
    void service(String brand) {
        System.out.println("Basic service booked for " + brand + ".");
    }

    // Differs by NUMBER: 2 parameters (String, int)
    void service(String brand, int km) {
        System.out.println(km + " km checkup booked for " + brand + ".");
    }

    // Differs by DATA TYPE: (String, boolean) instead of (String, int)
    void service(String brand, boolean deepClean) {
        System.out.println("Service for " + brand + " | Deep clean: " + deepClean);
    }

    // Differs by ORDER: (int, String) instead of (String, int)
    void service(int km, String brand) {
        System.out.println(brand + " due for " + km + " km inspection.");
    }

    // COMPILE ERROR if uncommented: same parameter list, only return type differs
    // int service(String brand) {
    //     return 1;
    // }
}

// ------------------------------------------------------------
// 3. RUNTIME POLYMORPHISM  &  4. METHOD OVERRIDING
// ------------------------------------------------------------
// - A child class provides its own version of a method that
//   already exists in its parent class.
//
// Key rules:
//   1. Exact same method name and parameter list (signature).
//   2. Return type must be the same or a subtype (covariant).
//   3. Access modifier cannot be more restrictive than the parent's
//      (e.g., public in parent cannot become private in child).
//   4. Cannot override private, static, or final methods (or constructors).
//   5. Use @Override so the compiler catches typos in the signature.
//   6. Redefining a static method in a child is called "method hiding",
//      NOT overriding.
class Vehicle {
    String label = "Vehicle"; // Field (used to show non-dynamic lookup)
    String brand;

    Vehicle(String brand) {
        this.brand = brand;
    }

    void start() {
        System.out.println(brand + ": generic vehicle started.");
    }

    static void showType() {
        System.out.println("Static method: Vehicle");
    }
}

class Car extends Vehicle {
    String label = "Car"; // Hides Vehicle.label (does NOT override it)

    Car(String brand) {
        super(brand);
    }

    @Override
    void start() {
        System.out.println(brand + ": turned key, petrol engine roaring.");
    }

    // Static method HIDING (not overriding)
    static void showType() {
        System.out.println("Static method: Car");
    }

    // Extra method that exists ONLY in Car
    void openTrunk() {
        System.out.println(brand + ": trunk opened.");
    }
}

class ElectricCar extends Vehicle {
    String label = "ElectricCar";

    ElectricCar(String brand) {
        super(brand);
    }

    @Override
    void start() {
        System.out.println(brand + ": pressed button, silent EV motor ready.");
    }
}

class Bike extends Vehicle {
    String label = "Bike";

    Bike(String brand) {
        super(brand);
    }

    @Override
    void start() {
        System.out.println(brand + ": kick-started, engine idling.");
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        System.out.println("--- 1. Compile-time Polymorphism (Method Overloading) ---");
        ServiceCenter sc = new ServiceCenter();
        sc.service("Tata Nexon");           // Compiler picks (String)
        sc.service("Maruti Swift", 10000);  // Compiler picks (String, int)
        sc.service("Hyundai Creta", true);  // Compiler picks (String, boolean)
        sc.service(20000, "Honda City");    // Compiler picks (int, String)

        // ----------------------------------------------------
        // 5. DYNAMIC METHOD DISPATCH (Upcasting + Runtime Lookup)
        // ----------------------------------------------------
        // - The mechanism that makes runtime polymorphism work.
        // - A PARENT reference variable holds a CHILD object
        //   (e.g., Vehicle v = new Car(...)).
        // - When an overridden method is called on "v", the JVM
        //   checks the ACTUAL object type at runtime and runs
        //   that class's version — NOT the reference type's version.
        //
        // Important limits:
        //   * Cannot call child-only methods (like openTrunk())
        //     directly through a parent reference.
        //   * Fields and static methods are resolved using the
        //     REFERENCE type at compile time (NOT dynamically dispatched).

        System.out.println("\n--- 2. Runtime Polymorphism & Dynamic Method Dispatch ---");
        Vehicle v; // Single parent reference variable

        v = new Car("Maruti Swift");
        v.start(); // Runs Car's start()

        v = new ElectricCar("Tata Nexon EV");
        v.start(); // Runs ElectricCar's start()

        v = new Bike("Royal Enfield");
        v.start(); // Runs Bike's start()

        // Practical payoff: one loop works for every Vehicle subtype
        System.out.println("\n--- 3. Dynamic Dispatch with Vehicle[] array ---");
        Vehicle[] garage = {
            new Car("Hyundai Creta"),
            new ElectricCar("MG ZS EV"),
            new Bike("Honda Activa")
        };
        for (Vehicle item : garage) {
            item.start();
        }

        // Checking what is NOT dynamically dispatched
        System.out.println("\n--- 4. What is NOT dynamically dispatched ---");
        Vehicle ref = new Car("Tata Punch");
        System.out.println("Field (ref.label)  : " + ref.label); // Vehicle (reference type)
        Vehicle.showType();                                          // Vehicle (static hiding; prefer Vehicle.showType())
        ref.start();                                             // Car (overridden instance method)
        // ref.openTrunk(); // COMPILE ERROR: Vehicle class has no openTrunk()
    }
}

/*
 * ============================================================
 * EXPECTED OUTPUT
 * ============================================================
 * --- 1. Compile-time Polymorphism (Method Overloading) ---
 * Basic service booked for Tata Nexon.
 * 10000 km checkup booked for Maruti Swift.
 * Service for Hyundai Creta | Deep clean: true
 * Honda City due for 20000 km inspection.
 *
 * --- 2. Runtime Polymorphism & Dynamic Method Dispatch ---
 * Maruti Swift: turned key, petrol engine roaring.
 * Tata Nexon EV: pressed button, silent EV motor ready.
 * Royal Enfield: kick-started, engine idling.
 *
 * --- 3. Dynamic Dispatch with Vehicle[] array ---
 * Hyundai Creta: turned key, petrol engine roaring.
 * MG ZS EV: pressed button, silent EV motor ready.
 * Honda Activa: kick-started, engine idling.
 *
 * --- 4. What is NOT dynamically dispatched ---
 * Field (ref.label)  : Vehicle
 * Static method: Vehicle
 * Tata Punch: turned key, petrol engine roaring.
 */