package edu.course.lab05;

import java.util.Objects;

public final class ValidationError {
    private final int lineNumber;
    private final String field;
    private final String message;

    public ValidationError(int lineNumber, String field, String message) {
        if (lineNumber < 1) {
            throw new IllegalArgumentException("lineNumber must be >= 1");
        }
        this.lineNumber = lineNumber;
        this.field = Objects.requireNonNull(field, "field must not be null");
        this.message = Objects.requireNonNull(message, "message must not be null");
    }

    public int lineNumber() {
        return lineNumber;
    }

    public String field() {
        return field;
    }

    public String message() {
        return message;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ValidationError that)) return false;
        return lineNumber == that.lineNumber
                && Objects.equals(field, that.field)
                && Objects.equals(message, that.message);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lineNumber, field, message);
    }

    @Override
    public String toString() {
        return "ValidationError{" +
                "lineNumber=" + lineNumber +
                ", field='" + field + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}
