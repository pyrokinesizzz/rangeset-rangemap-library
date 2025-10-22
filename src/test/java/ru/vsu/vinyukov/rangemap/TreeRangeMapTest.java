package ru.vsu.vinyukov.rangemap;

import ru.vsu.vinyukov.rangemap.impl.TreeRangeMap;
import ru.vsu.vinyukov.model.Range;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Assertions;

import java.util.Map;

class TreeRangeMapTest {

    private TreeRangeMap<Integer, String> rangeMap;

    @BeforeEach
    void setUp() {
        rangeMap = new TreeRangeMap<>();
    }

    @Test
    void testPutAndGet() {
        rangeMap.put(new Range<>(1, 5, true, true), "Low");
        rangeMap.put(new Range<>(6, 10, true, true), "High");

        Assertions.assertEquals("Low", rangeMap.get(3));
        Assertions.assertEquals("High", rangeMap.get(8));
        Assertions.assertNull(rangeMap.get(15));
    }

    @Test
    void testPutOverlappingRanges() {
        rangeMap.put(new Range<>(1, 5, true, true), "First");
        rangeMap.put(new Range<>(3, 7, true, true), "Second");

        Assertions.assertEquals("Second", rangeMap.get(4));
        Assertions.assertEquals("Second", rangeMap.get(6));
        Assertions.assertNull(rangeMap.get(1));
    }

    @Test
    void testRemoveByRange() {
        rangeMap.put(new Range<>(1, 5, true, true), "Value");
        rangeMap.remove(new Range<>(1, 5, true, true));

        Assertions.assertNull(rangeMap.get(3));
        Assertions.assertTrue(rangeMap.isEmpty());
    }

    @Test
    void testRemoveByKey() {
        rangeMap.put(new Range<>(1, 5, true, true), "Value");
        rangeMap.remove(3);

        Assertions.assertNull(rangeMap.get(3));
        Assertions.assertTrue(rangeMap.isEmpty());
    }

    @Test
    void testGetEntry() {
        rangeMap.put(new Range<>(1, 5, true, true), "Test");

        Map.Entry<Range<Integer>, String> entry = rangeMap.getEntry(3);
        Assertions.assertNotNull(entry);
        Assertions.assertEquals("Test", entry.getValue());
        Assertions.assertEquals(1, entry.getKey().getLower());
        Assertions.assertEquals(5, entry.getKey().getUpper());
    }

    @Test
    void testAsMapOfRanges() {
        rangeMap.put(new Range<>(1, 3, true, true), "A");
        rangeMap.put(new Range<>(4, 6, true, true), "B");

        var map = rangeMap.asMapOfRanges();
        Assertions.assertEquals(2, map.size());
    }

    @Test
    void testAsKeySet() {
        rangeMap.put(new Range<>(1, 3, true, true), "A");

        var keySet = rangeMap.asKeySet();
        Assertions.assertEquals(1, keySet.size());
        Assertions.assertTrue(keySet.contains(new Range<>(1, 3, true, true)));
    }

    @Test
    void testValues() {
        rangeMap.put(new Range<>(1, 3, true, true), "A");
        rangeMap.put(new Range<>(4, 6, true, true), "B");

        var values = rangeMap.values();
        Assertions.assertEquals(2, values.size());
        Assertions.assertTrue(values.contains("A"));
        Assertions.assertTrue(values.contains("B"));
    }

    @Test
    void testSizeAndIsEmpty() {
        Assertions.assertTrue(rangeMap.isEmpty());
        rangeMap.put(new Range<>(1, 3, true, true), "A");
        Assertions.assertFalse(rangeMap.isEmpty());
        Assertions.assertEquals(1, rangeMap.size());
    }
}