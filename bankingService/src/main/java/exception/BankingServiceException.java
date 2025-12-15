package main.java.exception;

public class BankingServiceException extends RuntimeException {
    public BankingServiceException(String message) {
        super(message);
    }

}
