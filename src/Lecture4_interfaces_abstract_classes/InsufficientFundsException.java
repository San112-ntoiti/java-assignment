package Lecture4_interfaces_abstract_classes;

public class InsufficientFundsException extends Exception {
    public InsufficientFundsException() { super(); }
    public InsufficientFundsException(String message) { super(message); }
}
