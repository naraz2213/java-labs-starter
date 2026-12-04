package edu.course.lab05;

import java.util.Objects;

public final class DataSample {
    private final String id;
    private final String label;
    private final String source;
    private final int featureCount;
    private final SampleStatus status;

    public DataSample(String id, String label, String source, int featureCount, SampleStatus status) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id must not be blank");
        }
        if (label == null || label.isBlank()) {
            throw new IllegalArgumentException("label must not be blank");
        }
        if (source == null || source.isBlank()) {
            throw new IllegalArgumentException("source must not be blank");
        }
        if (featureCount <= 0) {
            throw new IllegalArgumentException("featureCount must be positive");
        }
        this.id = id;
        this.label = label;
        this.source = source;
        this.featureCount = featureCount;
        this.status = Objects.requireNonNull(status, "status must not be null");
    }

    public String id() {
        return id;
    }

    public String label() {
        return label;
    }

    public String source() {
        return source;
    }

    public int featureCount() {
        return featureCount;
    }

    public SampleStatus status() {
        return status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DataSample that)) return false;
        return featureCount == that.featureCount
                && Objects.equals(id, that.id)
                && Objects.equals(label, that.label)
                && Objects.equals(source, that.source)
                && status == that.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, label, source, featureCount, status);
    }

    @Override
    public String toString() {
        return "DataSample{" +
                "id='" + id + '\'' +
                ", label='" + label + '\'' +
                ", source='" + source + '\'' +
                ", featureCount=" + featureCount +
                ", status=" + status +
                '}';
    }
}
