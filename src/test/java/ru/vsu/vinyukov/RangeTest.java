package ru.vsu.vinyukov;

import ru.vsu.vinyukov.model.Range;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

class RangeTest {

    @Test
    void testRangeCreation() {
        Range<Integer> range = new Range<>(1, 10, true, true);

        Assertions.assertEquals(1, range.getLower());
        Assertions.assertEquals(10, range.getUpper());
        Assertions.assertTrue(range.isLowerInclusive());
        Assertions.assertTrue(range.isUpperInclusive());
    }

    @Test
    void testRangeCreationInvalidBounds() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Range<>(10, 1, true, true);
        });
    }

    @Test
    void testContains() {
        Range<Integer> range = new Range<>(1, 10, true, true);

        Assertions.assertTrue(range.contains(5));
        Assertions.assertTrue(range.contains(1));
        Assertions.assertTrue(range.contains(10));
        Assertions.assertFalse(range.contains(0));
        Assertions.assertFalse(range.contains(11));
    }

    @Test
    void testContainsExclusiveBounds() {
        Range<Integer> range = new Range<>(1, 10, false, false);

        Assertions.assertTrue(range.contains(5));
        Assertions.assertFalse(range.contains(1));
        Assertions.assertFalse(range.contains(10));
    }

    @Test
    void testIntersects() {
        Range<Integer> range1 = new Range<>(1, 10, true, true);
        Range<Integer> range2 = new Range<>(5, 15, true, true);
        Range<Integer> range3 = new Range<>(11, 20, true, true);

        Assertions.assertTrue(range1.intersects(range2));
        Assertions.assertTrue(range2.intersects(range1));
        Assertions.assertFalse(range1.intersects(range3));
    }

    @Test
    void testIntersection() {
        Range<Integer> range1 = new Range<>(1, 10, true, true);
        Range<Integer> range2 = new Range<>(5, 15, true, true);

        Range<Integer> intersection = range1.intersection(range2);

        Assertions.assertEquals(5, intersection.getLower());
        Assertions.assertEquals(10, intersection.getUpper());
        Assertions.assertTrue(intersection.isLowerInclusive());
        Assertions.assertTrue(intersection.isUpperInclusive());
    }

    @Test
    void testIsConnected() {
        Range<Integer> range1 = new Range<>(1, 10, true, true);
        Range<Integer> range2 = new Range<>(10, 20, true, true);

        Assertions.assertTrue(range1.isConnected(range2));
    }

    @Test
    void testSpan() {
        Range<Integer> range1 = new Range<>(1, 5, true, true);
        Range<Integer> range2 = new Range<>(3, 10, true, true);

        Range<Integer> span = range1.span(range2);

        Assertions.assertEquals(1, span.getLower());
        Assertions.assertEquals(10, span.getUpper());
    }

    @Test
    void testEqualsAndHashCode() {
        Range<Integer> range1 = new Range<>(1, 10, true, true);
        Range<Integer> range2 = new Range<>(1, 10, true, true);
        Range<Integer> range3 = new Range<>(1, 10, false, true);

        Assertions.assertEquals(range1, range2);
        Assertions.assertNotEquals(range1, range3);
        Assertions.assertEquals(range1.hashCode(), range2.hashCode());
    }

    @Test
    void testToString() {
        Range<Integer> range = new Range<>(1, 10, true, false);
        Assertions.assertEquals("[1,10)", range.toString());
    }
}