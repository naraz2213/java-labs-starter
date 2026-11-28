package edu.course.lab04;

import java.util.Objects;

public final class DataSample {

    private final String description;

    public DataSample(String description) {
        this.description = Objects.requireNonNull(description, "description");
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "DataSample{" + description + "}";
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        DataSample that = (DataSample) other;
        return description.equals(that.description);
    }

    @Override
    public int hashCode() {
        return description.hashCode();
    }
}