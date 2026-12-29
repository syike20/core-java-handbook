// ============================================================
// 1. INTERFACE (Contract / Blueprint)
// - Defines what a class must do, not how.
// - Variables are implicitly `public static final` (constants).
// - Abstract methods are implicitly `public abstract`.
// - Cannot be instantiated directly; supports `extends` between interfaces.
// ============================================================
interface PaymentGateway {
    String CURRENCY = "INR"; // public static final

    void pay(double amount); // public abstract

    // --------------------------------------------------------
    // 3. DEFAULT METHODS (Java 8+)
    // - Have a body inside the interface.
    // - Prevent breaking existing implementations when adding methods.
    // - Inherited by implementing classes; can be overridden.
    // --------------------------------------------------------
    default void printReceipt(double amount) {
        System.out.println("Receipt: Paid " + CURRENCY + " " + amount);
    }

    // --------------------------------------------------------
    // 4. STATIC METHODS (Java 8+)
    // - Belong to the interface itself, NOT to instances.
    // - Called as PaymentGateway.isValidAmount(...).
    // - Cannot be overridden by implementing classes.
    // --------------------------------------------------------
    static boolean isValidAmount(double amount) {
        return amount > 0;
    }
}

// Second interface for demonstrating multiple inheritance of type
interface Refundable {
    void refund(double amount);

    default void printReceipt(double amount) {
        System.out.println("Refund Receipt: " + amount);
    }
}

// ============================================================
// 5. FUNCTIONAL INTERFACE (Java 8+)
// - Has exactly ONE abstract method (SAM).
// - @FunctionalInterface enforces this at compile time.
// - Can still have default, static, and Object-class methods.
// - Target for lambda expressions and method references.
// ============================================================
@FunctionalInterface
interface FeeCalculator {
    double calculate(double amount);
}

// ============================================================
// 6. MARKER INTERFACE
// - Has NO methods and NO fields (empty contract).
// - Tags/marks a class for JVM, compiler, or framework metadata checks
//   (e.g., Serializable, Cloneable, RandomAccess).
// - Modern Java often uses annotations instead, though marker interfaces remain.
// ============================================================
interface AuditEligible {
}

// ============================================================
// 2. MULTIPLE INTERFACES
// - Java avoids multiple class inheritance (diamond ambiguity),
//   but allows a class to `implements` multiple interfaces.
// - If two interfaces declare the same `default` method, the class
//   MUST override it to resolve the conflict.
// ============================================================
class UpiPayment implements PaymentGateway, Refundable, AuditEligible {
    private final String upiId;

    UpiPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void pay(double amount) {
        System.out.println("UPI (" + upiId + ") debited INR " + amount);
    }

    @Override
    public void refund(double amount) {
        System.out.println("UPI (" + upiId + ") refunded INR " + amount);
    }

    // Required conflict resolution between PaymentGateway.printReceipt and Refundable.printReceipt
    @Override
    public void printReceipt(double amount) {
        PaymentGateway.super.printReceipt(amount);
    }
}

public class Interfaces {
    public static void main(String[] args) {
        double amount = 1250.0;

        if (PaymentGateway.isValidAmount(amount)) { // static method call
            UpiPayment payment = new UpiPayment("rahul@okaxis");
            payment.pay(amount);
            payment.printReceipt(amount);          // resolved default method
            payment.refund(250.0);

            // Marker interface check (runtime/reflection metadata)
            if (payment instanceof AuditEligible) {
                System.out.println("Marked for audit logging.");
            }
        }

        // Functional interface via lambda
        FeeCalculator gstFee = amt -> amt * 0.18;
        System.out.println("GST: " + gstFee.calculate(amount));
    }
}