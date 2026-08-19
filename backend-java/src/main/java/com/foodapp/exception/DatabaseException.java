package com.foodapp.exception;

/**
 * Custom runtime exception for wrapping SQL and Database Access errors
 * in the Food Delivery Application architecture.
 */
public class DatabaseException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public DatabaseException(String message) {
        super(message);
    }

    public DatabaseException(String message, Throwable cause) {
        super(message, cause);
    }
}
