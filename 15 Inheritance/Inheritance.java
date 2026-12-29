/*
 * ============================================================
 * 15. INHERITANCE
 * ============================================================
 * - One class (child / subclass) acquires the accessible fields
 *   and methods of another class (parent / superclass) using "extends".
 * - Represents an "IS-A" relationship (a Car IS-A Vehicle).
 *
 * Key points:
 *   1. Code reuse     : write common features once in the parent.
 *   2. Extensibility  : child adds new features or overrides parent ones.
 *   3. Not inherited  : private members (not directly accessible by child)
 *                       and constructors (called via super()).
 *   4. Root class     : every class implicitly extends java.lang.Object.
 *   5. One parent max : a Java class can directly extend only ONE class.
 *   6. final classes  : cannot be extended by any class.
 */

// Base class (Parent / Superclass)
class Vehicle {
    String brand;
    int wheels;

    Vehicle(String brand, int wheels) {
        this.brand = brand;
        this.wheels = wheels;
    }

    void start() {
        System.out.println(brand + " (" + wheels + " wheels) started.");
    }

    void stop() {
        System.out.println(brand + " stopped.");
    }
}

// ------------------------------------------------------------
// 1. SINGLE INHERITANCE
// ------------------------------------------------------------
// - One child class extends one parent class.
// - Chain: Vehicle -> Car
// - Car reuses brand, wheels, start(), and stop() from Vehicle,
//   and adds its own car-specific field and method.
class Car extends Vehicle {
    int doors;

    Car(String brand, int doors) {
        super(brand, 4); // Calls Vehicle's constructor
        this.doors = doors;
    }

    void openTrunk() {
        System.out.println(brand + ": Trunk opened (" + doors + "-door car).");
    }
}

// ------------------------------------------------------------
// 2. MULTILEVEL INHERITANCE
// ------------------------------------------------------------
// - A class extends a child class, forming a chain of 3+ levels.
// - Chain: Vehicle -> Car -> ElectricCar
// - ElectricCar inherits from BOTH Car and Vehicle.
// - Note: "super" only reaches the immediate parent (Car).
class ElectricCar extends Car {
    int batteryKwh;

    ElectricCar(String brand, int doors, int batteryKwh) {
        super(brand, doors); // Calls Car's constructor (which calls Vehicle's)
        this.batteryKwh = batteryKwh;
    }

    void charge() {
        System.out.println(brand + ": Charging " + batteryKwh + " kWh battery.");
    }
}

// ------------------------------------------------------------
// 3. HIERARCHICAL INHERITANCE
// ------------------------------------------------------------
// - Multiple child classes extend the SAME single parent class.
// - Structure: Car extends Vehicle, AND Bike extends Vehicle.
// - Both reuse Vehicle's code, but siblings are independent:
//   Bike cannot access Car's doors or openTrunk(), and Car
//   cannot access Bike's hasCarrier or kickStart().
class Bike extends Vehicle {
    boolean hasCarrier;

    Bike(String brand, boolean hasCarrier) {
        super(brand, 2); // Calls Vehicle's constructor
        this.hasCarrier = hasCarrier;
    }

    void kickStart() {
        System.out.println(brand + ": Kick-started. Carrier: " + hasCarrier);
    }
}

// ------------------------------------------------------------
// 4. WHY MULTIPLE INHERITANCE (FOR CLASSES) ISN'T SUPPORTED
// ------------------------------------------------------------
// - Multiple inheritance = one class extending TWO or more
//   parent classes at the same time.
// - Java disallows this for classes mainly because of the
//   "Diamond Problem" (ambiguity):
//
//     Example chain:
//       Vehicle (defines refuel())
//         -> PetrolCar (overrides refuel() -> "Fill petrol")
//         -> ElectricPlugin (overrides refuel() -> "Charge battery")
//         -> HybridCar extends PetrolCar, ElectricPlugin  [NOT ALLOWED]
//
//   When hybrid.refuel() is called, Java cannot decide whether to
//   run PetrolCar's version or ElectricPlugin's version.
//   The same conflict applies to shared fields and constructor calls.
//
// - Java's design choice: keep the language simpler and avoid
//   complex conflict-resolution rules (such as C++ virtual inheritance).
//
// - How Java solves it when you need multiple behaviours:
//   A class can extend ONE class and implement MULTIPLE interfaces.
//   If two interfaces share the same default method, Java forces
//   the child class to explicitly override it so there is no ambiguity.

interface FuelPowered {
    default void refuel() {
        System.out.println("Filling petrol tank.");
    }
}

interface Chargeable {
    default void refuel() {
        System.out.println("Charging battery pack.");
    }
}

// Valid: 1 parent class (Vehicle) + 2 interfaces
class HybridCar extends Vehicle implements FuelPowered, Chargeable {
    HybridCar(String brand) {
        super(brand, 4);
    }

    // COMPILE ERROR if omitted, because both interfaces define refuel()
    @Override
    public void refuel() {
        FuelPowered.super.refuel(); // Explicitly pick one, or both
        Chargeable.super.refuel();
    }
}

// COMPILE ERROR if uncommented: Java allows only one class after "extends"
// class BrokenHybrid extends PetrolCar, ElectricPlugin { }

public class Inheritance {
    public static void main(String[] args) {
        System.out.println("--- 1. Single Inheritance (Vehicle -> Car) ---");
        Car car = new Car("Maruti Swift", 4);
        car.start();     // Inherited from Vehicle
        car.openTrunk(); // Defined in Car
        car.stop();      // Inherited from Vehicle

        System.out.println("\n--- 2. Multilevel Inheritance (Vehicle -> Car -> ElectricCar) ---");
        ElectricCar ev = new ElectricCar("Tata Nexon EV", 4, 45);
        ev.start();      // Inherited from Vehicle (grandparent)
        ev.openTrunk();  // Inherited from Car (parent)
        ev.charge();     // Defined in ElectricCar
        ev.stop();       // Inherited from Vehicle

        System.out.println("\n--- 3. Hierarchical Inheritance (Vehicle -> Car & Bike) ---");
        Bike bike = new Bike("Royal Enfield", true);
        bike.start();     // Inherited from Vehicle
        bike.kickStart(); // Defined in Bike
        bike.stop();      // Inherited from Vehicle
        // bike.openTrunk(); // COMPILE ERROR: Bike does not inherit from Car

        System.out.println("\n--- 4. Multiple Behaviour via Interfaces (Safe Alternative) ---");
        HybridCar hybrid = new HybridCar("Toyota Hyryder");
        hybrid.start();  // Inherited from Vehicle
        hybrid.refuel(); // Resolved explicitly in HybridCar
        hybrid.stop();   // Inherited from Vehicle
    }
}

/*
 * ============================================================
 * EXPECTED OUTPUT
 * ============================================================
 * --- 1. Single Inheritance (Vehicle -> Car) ---
 * Maruti Swift (4 wheels) started.
 * Maruti Swift: Trunk opened (4-door car).
 * Maruti Swift stopped.
 *
 * --- 2. Multilevel Inheritance (Vehicle -> Car -> ElectricCar) ---
 * Tata Nexon EV (4 wheels) started.
 * Tata Nexon EV: Trunk opened (4-door car).
 * Tata Nexon EV: Charging 45 kWh battery.
 * Tata Nexon EV stopped.
 *
 * --- 3. Hierarchical Inheritance (Vehicle -> Car & Bike) ---
 * Royal Enfield (2 wheels) started.
 * Royal Enfield: Kick-started. Carrier: true
 * Royal Enfield stopped.
 *
 * --- 4. Multiple Behaviour via Interfaces (Safe Alternative) ---
 * Toyota Hyryder (4 wheels) started.
 * Filling petrol tank.
 * Charging battery pack.
 * Toyota Hyryder stopped.
 */