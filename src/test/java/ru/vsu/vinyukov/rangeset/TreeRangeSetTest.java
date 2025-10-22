package ru.vsu.vinyukov.rangeset;

import ru.vsu.vinyukov.rangeset.impl.TreeRangeSet;
import ru.vsu.vinyukov.model.Range;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Assertions;

import java.util.Set;

class TreeRangeSetTest {

    private TreeRangeSet<Integer> rangeSet;

    @BeforeEach
    void setUp() {
        rangeSet = new TreeRangeSet<>();
    }

    @Test
    void testAddRange() {
        rangeSet.add(new Range<>(1, 5, true, true));

        Assertions.assertFalse(rangeSet.isEmpty());
        Assertions.assertEquals(1, rangeSet.size());
        Assertions.assertTrue(rangeSet.contains(3));
    }

    @Test
    void testAddMergingRanges() {
        rangeSet.add(new Range<>(1, 5, true, true));
        rangeSet.add(new Range<>(3, 7, true, true));

        Assertions.assertEquals(1, rangeSet.size());
        Assertions.assertTrue(rangeSet.contains(6));
    }

    @Test
    void testAddElement() {
        rangeSet.add(5);

        Assertions.assertTrue(rangeSet.contains(5));
        Assertions.assertEquals(1, rangeSet.size());
    }

    @Test
    void testRemoveRange() {
        rangeSet.add(new Range<>(1, 10, true, true));
        rangeSet.remove(new Range<>(4, 6, true, true));

        Assertions.assertTrue(rangeSet.contains(3));
        Assertions.assertFalse(rangeSet.contains(5));
        Assertions.assertTrue(rangeSet.contains(7));
    }

    @Test
    void testRemoveElement() {
        rangeSet.add(new Range<>(1, 10, true, true));
        rangeSet.remove(5);

        Assertions.assertFalse(rangeSet.contains(5));
    }

    @Test
    void testIntersects() {
        rangeSet.add(new Range<>(1, 5, true, true));

        Assertions.assertTrue(rangeSet.intersects(new Range<>(3, 7, true, true)));
        Assertions.assertFalse(rangeSet.intersects(new Range<>(6, 10, true, true)));
    }

    @Test
    void testSpan() {
        rangeSet.add(new Range<>(1, 3, true, true));
        rangeSet.add(new Range<>(5, 7, true, true));

        Range<Integer> span = rangeSet.span();
        Assertions.assertEquals(1, span.getLower());
        Assertions.assertEquals(7, span.getUpper());
    }

    @Test
    void testAsRanges() {
        rangeSet.add(new Range<>(1, 3, true, true));
        rangeSet.add(new Range<>(5, 7, true, true));

        Set<Range<Integer>> ranges = rangeSet.asRanges();
        Assertions.assertEquals(2, ranges.size());
    }

    @Test
    void testClear() {
        rangeSet.add(new Range<>(1, 5, true, true));
        rangeSet.clear();

        Assertions.assertTrue(rangeSet.isEmpty());
        Assertions.assertEquals(0, rangeSet.size());
    }
}