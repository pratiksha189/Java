package Assignments.MyExceptions;

public class EcomExceptions {
    public class PaymentException extends Exception {
        public PaymentException(String msg) { super(msg); }
    }

    public class InventoryException extends Exception {
        public InventoryException(String msg) { super(msg); }
    }

    public class ShippingException extends Exception {
        public ShippingException(String msg) { super(msg); }
    }

}
