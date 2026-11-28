package edu.course.lab04;

import java.util.Objects;

public final class SampleId {

    private final String datasetName;
    private final int observationNumber;

    public SampleId(String datasetName, int observationNumber) {
        this.datasetName = Objects.requireNonNull(datasetName, "datasetName");
        this.observationNumber = observationNumber;
    }

    public String getDatasetName() {
        return datasetName;
    }

    public int getObservationNumber() {
        return observationNumber;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        SampleId that = (SampleId) other;
        return observationNumber == that.observationNumber
                && datasetName.equals(that.datasetName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(datasetName, observationNumber);
    }

    @Override
    public String toString() {
        return "SampleId{" + datasetName + "#" + observationNumber + "}";
    }
}