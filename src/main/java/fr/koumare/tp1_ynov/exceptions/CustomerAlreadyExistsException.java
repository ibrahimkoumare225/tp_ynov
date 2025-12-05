package fr.koumare.tp1_ynov.exceptions;

public class CustomerAlreadyExistsException extends RuntimeException {

    private final String conflictField;

    public CustomerAlreadyExistsException(String conflictField, String message) {
        super(message);
        this.conflictField = conflictField;
    }
    public String getConflictField() {
        return conflictField;
    }
}
