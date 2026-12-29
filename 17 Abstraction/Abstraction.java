/*
 * ============================================================
 * 17. ABSTRACTION
 * ============================================================
 * - Hiding internal implementation details and exposing only
 *   the essential features (the "what", not the "how").
 * - Example: a driver uses start() and refuel() without needing
 *   to know how the engine or battery works internally.
 *
 * In Java, abstraction is achieved using:
 *   1. Abstract classes  (0% to 100% abstraction)
 *   2. Interfaces        (typically used for full contract abstraction)
 */

// ------------------------------------------------------------
// 1. ABSTRACT CLASS
// ------------------------------------------------------------
// - Declared with the "abstract" keyword.
// - CANNOT be instantiated directly (new Vehicle(...) is an error).
// - CAN be used as a reference type for polymorphism.
// - Can hold abstract methods (no body), concrete methods (with body),
//   fields, static members, and final methods.
// - CAN have a constructor (runs via super() when a child object is created).
// - Cannot be marked "final" (it is meant to be extended).
abstract class Vehicle {
    String brand;
    static int totalVehicles = 0;

    // Constructor in an abstract class: sets up common parent fields
    Vehicle(String brand) {
        this.brand = brand;
        totalVehicles++;
        System.out.println("[Vehicle constructor] Ready: " + brand);
    }

    // --------------------------------------------------------
    // 2. ABSTRACT METHODS
    // --------------------------------------------------------
    // - Declared with "abstract" and NO body (ends with ';').
    // - Acts as a rule/contract: every concrete child class MUST
    //   implement (override) it with its own logic.
    // - Allowed ONLY inside an abstract class (or interface).
    // - CANNOT be private, static, or final (all three block overriding).
    abstract void start();
    abstract void refuel();

    // Illegal abstract method declarations (COMPILE ERRORS):
    // private abstract void secret();
    // static abstract void check();
    // final abstract void locked();

    // Concrete method (normal method with body) — inherited as-is
    void stop() {
        System.out.println(brand + ": stopped.");
    }

    // Final concrete method — shared and cannot be overridden
    final void honk() {
        System.out.println(brand + ": Beep beep!");
    }

    // Static method — called via Vehicle.showTotal()
    static void showTotal() {
        System.out.println("Total vehicles created: " + totalVehicles);
    }
}

// ------------------------------------------------------------
// Partial Implementation (Child Stays Abstract)
// ------------------------------------------------------------
// - A child that does NOT implement all inherited abstract methods
//   must itself be declared "abstract".
// - FourWheeler implements start(), leaves refuel() abstract.
abstract class FourWheeler extends Vehicle {
    FourWheeler(String brand) {
        super(brand);
    }

    @Override
    void start() {
        System.out.println(brand + ": push-button ignition ON.");
    }

    void openDoors() {
        System.out.println(brand + ": all 4 doors unlocked.");
    }
}

// Concrete subclass of FourWheeler: only needs to implement refuel()
class PetrolCar extends FourWheeler {
    PetrolCar(String brand) {
        super(brand);
    }

    @Override
    void refuel() {
        System.out.println(brand + ": filled petrol tank.");
    }
}

// Concrete subclass of Vehicle: must implement BOTH start() and refuel()
class ElectricCar extends Vehicle {
    ElectricCar(String brand) {
        super(brand);
    }

    @Override
    void start() {
        System.out.println(brand + ": silent EV motor activated.");
    }

    @Override
    void refuel() {
        System.out.println(brand + ": plugged into DC fast charger.");
    }
}

class Bike extends Vehicle {
    Bike(String brand) {
        super(brand);
    }

    @Override
    void start() {
        System.out.println(brand + ": kick-started.");
    }

    @Override
    void refuel() {
        System.out.println(brand + ": topped up 2-wheeler fuel tank.");
    }
}

// An abstract class can even have ZERO abstract methods
// (still cannot be instantiated directly; meant only to be extended)
abstract class BaseNote {
    void show() {
        System.out.println("Concrete method inside an abstract class with 0 abstract methods.");
    }
}

class TripNote extends BaseNote { }

public class Abstraction {
    public static void main(String[] args) {
        // COMPILE ERRORS if uncommented: cannot instantiate abstract classes
        // Vehicle v = new Vehicle("Generic");
        // FourWheeler fw = new FourWheeler("Generic Car");
        // BaseNote n = new BaseNote();

        System.out.println("--- 1. Creating concrete subclass objects ---");
        Vehicle car = new PetrolCar("Maruti Swift");
        Vehicle ev = new ElectricCar("Tata Nexon EV");
        Vehicle bike = new Bike("Royal Enfield");

        // Abstract parent reference hides exact implementation (polymorphism)
        System.out.println("\n--- 2. Using abstract methods via Vehicle reference ---");
        Vehicle[] fleet = { car, ev, bike };
        for (Vehicle v : fleet) {
            v.start();  // Calls each subclass's implementation
            v.refuel(); // Calls each subclass's implementation
            v.honk();   // Final concrete method from Vehicle
            v.stop();   // Concrete method from Vehicle
            System.out.println();
        }

        // Calling a method defined on the intermediate abstract class
        System.out.println("--- 3. Intermediate abstract class reference ---");
        FourWheeler fw = new PetrolCar("Hyundai Creta");
        fw.openDoors();
        fw.refuel();

        System.out.println("\n--- 4. Static method & 0-abstract-method class ---");
        Vehicle.showTotal();
        BaseNote note = new TripNote();
        note.show();
    }
}

/*
 * ============================================================
 * EXPECTED OUTPUT
 * ============================================================
 * --- 1. Creating concrete subclass objects ---
 * [Vehicle constructor] Ready: Maruti Swift
 * [Vehicle constructor] Ready: Tata Nexon EV
 * [Vehicle constructor] Ready: Royal Enfield
 *
 * --- 2. Using abstract methods via Vehicle reference ---
 * Maruti Swift: push-button ignition ON.
 * Maruti Swift: filled petrol tank.
 * Maruti Swift: Beep beep!
 * Maruti Swift: stopped.
 *
 * Tata Nexon EV: silent EV motor activated.
 * Tata Nexon EV: plugged into DC fast charger.
 * Tata Nexon EV: Beep beep!
 * Tata Nexon EV: stopped.
 *
 * Royal Enfield: kick-started.
 * Royal Enfield: topped up 2-wheeler fuel tank.
 * Royal Enfield: Beep beep!
 * Royal Enfield: stopped.
 *
 * --- 3. Intermediate abstract class reference ---
 * [Vehicle constructor] Ready: Hyundai Creta
 * Hyundai Creta: all 4 doors unlocked.
 * Hyundai Creta: filled petrol tank.
 *
 * --- 4. Static method & 0-abstract-method class ---
 * Total vehicles created: 4
 * Concrete method inside an abstract class with 0 abstract methods.
 */