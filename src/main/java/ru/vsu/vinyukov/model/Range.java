package ru.vsu.vinyukov.model;

import java.util.Objects;

public class Range<T extends Comparable<T>> implements Comparable<Range<T>> {
    private T lower;
    private T upper;
    private final boolean lowerInclusive;
    private final boolean upperInclusive;

    public Range(T lower, T upper, boolean lowerInclusive, boolean upperInclusive) {
        if (lower == null || upper == null) {
            throw new IllegalArgumentException("Lower and upper cannot be null");
        }
        if (lower.compareTo(upper) > 0) {
            throw new IllegalArgumentException("Lower bound cannot be greater than upper bound");
        }
        this.lower = lower;
        this.upper = upper;
        this.lowerInclusive = lowerInclusive;
        this.upperInclusive = upperInclusive;
    }

    public T getLower() { return lower; }
    public void setLower(T lower) { this.lower = lower; }
    public T getUpper() { return upper; }
    public void setUpper(T upper) { this.upper = upper; }
    public boolean isLowerInclusive() { return lowerInclusive; }
    public boolean isUpperInclusive() { return upperInclusive; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Range<?> range = (Range<?>) o;
        return lowerInclusive == range.lowerInclusive &&
                upperInclusive == range.upperInclusive &&
                Objects.equals(lower, range.lower) &&
                Objects.equals(upper, range.upper);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lower, upper, lowerInclusive, upperInclusive);
    }

    @Override
    public String toString() {
        char leftBracket = lowerInclusive ? '[' : '(';
        char rightBracket = upperInclusive ? ']' : ')';
        return leftBracket + lower.toString() + ',' + upper.toString() + rightBracket;
    }

    @Override
    public int compareTo(Range<T> other) {
        int cmp = this.lower.compareTo(other.lower);
        if (cmp != 0) return cmp;
        cmp = this.upper.compareTo(other.upper);
        if (cmp != 0) return cmp;
        cmp = Boolean.compare(this.lowerInclusive, other.lowerInclusive);
        if (cmp != 0) return cmp;
        return Boolean.compare(this.upperInclusive, other.upperInclusive);
    }

    public boolean contains(T value) {
        int lowerCompare = lower.compareTo(value);
        int upperCompare = upper.compareTo(value);
        boolean lowerOK = lowerInclusive ? lowerCompare <= 0 : lowerCompare < 0;
        boolean upperOK = upperInclusive ? upperCompare >= 0 : upperCompare > 0;
        return lowerOK && upperOK;
    }

    public boolean intersects(Range<T> other) {
        boolean condition1 = (upper.compareTo(other.lower) > 0) ||
                ((upper.compareTo(other.lower) == 0) && upperInclusive && other.lowerInclusive);
        boolean condition2 = (other.upper.compareTo(lower) > 0) ||
                ((other.upper.compareTo(lower) == 0) && other.upperInclusive && lowerInclusive);
        return condition1 && condition2;
    }

    public Range<T> intersection(Range<T> other) {
        if (!intersects(other)) {
            throw new IllegalArgumentException("Ranges do not intersect");
        }

        T lowValue = this.lower.compareTo(other.lower) >= 0 ? this.lower : other.lower;
        T upperValue = this.upper.compareTo(other.upper) <= 0 ? this.upper : other.upper;

        boolean lowInc = (this.lower.compareTo(other.lower) == 0) ?
                (this.lowerInclusive && other.lowerInclusive) :
                (this.lower.compareTo(other.lower) > 0 ? this.lowerInclusive : other.lowerInclusive);

        boolean upperInc = (this.upper.compareTo(other.upper) == 0) ?
                (this.upperInclusive && other.upperInclusive) :
                (this.upper.compareTo(other.upper) < 0 ? this.upperInclusive : other.upperInclusive);

        return new Range<>(lowValue, upperValue, lowInc, upperInc);
    }

    public boolean isConnected(Range<T> other) {
        return this.intersects(other) ||
                (this.upper.compareTo(other.lower) == 0 && (this.upperInclusive || other.lowerInclusive)) ||
                (other.upper.compareTo(this.lower) == 0 && (other.upperInclusive || this.lowerInclusive));
    }

    public Range<T> span(Range<T> other) {
        T lowValue = this.lower.compareTo(other.lower) <= 0 ? this.lower : other.lower;
        T upperValue = this.upper.compareTo(other.upper) >= 0 ? this.upper : other.upper;

        boolean lowInc = this.lower.compareTo(other.lower) <= 0 ? this.lowerInclusive : other.lowerInclusive;
        boolean upperInc = this.upper.compareTo(other.upper) >= 0 ? this.upperInclusive : other.upperInclusive;

        return new Range<>(lowValue, upperValue, lowInc, upperInc);
    }
}