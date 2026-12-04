package net.filipvanlaenen.kolektoj.collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import net.filipvanlaenen.kolektoj.Collection;
import net.filipvanlaenen.kolektoj.Map;
import net.filipvanlaenen.kolektoj.ModifiableCollection;
import net.filipvanlaenen.kolektoj.ModifiableMap;
import net.filipvanlaenen.kolektoj.ModifiableOrderedCollection;
import net.filipvanlaenen.kolektoj.OrderedCollection;
import net.filipvanlaenen.kolektoj.OrderedValueCollection;
import net.filipvanlaenen.kolektoj.UpdatableMap;
import net.filipvanlaenen.kolektoj.ValueCollection;
import net.filipvanlaenen.kolektoj.array.ArrayCollection;
import net.filipvanlaenen.kolektoj.array.ModifiableArrayCollection;
import net.filipvanlaenen.kolektoj.array.ModifiableOrderedArrayCollection;
import net.filipvanlaenen.kolektoj.array.OrderedArrayCollection;
import net.filipvanlaenen.kolektoj.hash.HashCollection;
import net.filipvanlaenen.kolektoj.hash.HashMap;
import net.filipvanlaenen.kolektoj.hash.ModifiableHashCollection;
import net.filipvanlaenen.kolektoj.hash.ModifiableHashMap;
import net.filipvanlaenen.kolektoj.hash.UpdatableHashMap;
import net.filipvanlaenen.kolektoj.linkedlist.LinkedListCollection;
import net.filipvanlaenen.kolektoj.linkedlist.ModifiableLinkedListCollection;
import net.filipvanlaenen.kolektoj.linkedlist.ModifiableOrderedLinkedListCollection;
import net.filipvanlaenen.kolektoj.linkedlist.OrderedLinkedListCollection;

/**
 * Unit tests on the {@link net.filipvanlaenen.kolektoj.collectors.Collectors} class.
 */
public class CollectorsTest {
    /**
     * The magic number three.
     */
    private static final int THREE = 3;
    /**
     * The magic number five.
     */
    private static final int FIVE = 5;

    /**
     * Verifies that collecting a stream produces an array collection correctly.
     */
    @Test
    public void toArrayCollectionShouldCollectCorrectly() {
        Collection<String> collection = Collection.of("one", "two", "three");
        ArrayCollection<String> result = collection.stream().collect(Collectors.toArrayCollection());
        assertTrue(result.containsSame(collection));
    }

    /**
     * Verifies that collecting a stream produces a collection correctly.
     */
    @Test
    public void toCollectionShouldCollectCorrectly() {
        Collection<String> collection = Collection.of("one", "two", "three");
        Collection<String> result = collection.stream().collect(Collectors.toCollection());
        assertTrue(result.containsSame(collection));
    }

    /**
     * Verifies that collecting a parallel stream produces a collection correctly.
     */
    @Test
    public void toCollectionOnParallelStreamShouldCollectCorrectly() {
        Collection<String> collection = Collection.of("one", "two", "three");
        Collection<String> result = collection.stream().parallel().collect(Collectors.toCollection());
        assertTrue(result.containsSame(collection));
    }

    /**
     * Verifies that collecting a stream produces a hash collection correctly.
     */
    @Test
    public void toHashCollectionShouldCollectCorrectly() {
        Collection<String> collection = Collection.of("one", "two", "three");
        HashCollection<String> result = collection.stream().collect(Collectors.toHashCollection());
        assertTrue(result.containsSame(collection));
    }

    /**
     * Verifies that collecting a stream produces a hash map correctly.
     */
    @Test
    public void toHashMapShouldCollectCorrectly() {
        Collection<String> collection = Collection.of("one", "two", "three");
        HashMap<Integer, String> result = collection.stream().collect(Collectors.toHashMap(s -> s.length(), s -> s));
        Map<Integer, String> expected = Map.of(THREE, "one", THREE, "two", FIVE, "three");
        assertTrue(result.containsSame(expected));
    }

    /**
     * Verifies that collecting a stream produces a linked list collection correctly.
     */
    @Test
    public void toLinkedListCollectionShouldCollectCorrectly() {
        Collection<String> collection = Collection.of("one", "two", "three");
        LinkedListCollection<String> result = collection.stream().collect(Collectors.toLinkedListCollection());
        assertTrue(result.containsSame(collection));
    }

    /**
     * Verifies that collecting a stream produces a map correctly.
     */
    @Test
    public void toMapShouldCollectCorrectly() {
        Collection<String> collection = Collection.of("one", "two", "three");
        Map<Integer, String> result = collection.stream().collect(Collectors.toMap(s -> s.length(), s -> s));
        Map<Integer, String> expected = Map.of(THREE, "one", THREE, "two", FIVE, "three");
        assertTrue(result.containsSame(expected));
    }

    /**
     * Verifies that collecting a parallel stream produces a map correctly.
     */
    @Test
    public void toMapOnParallelStreamShouldCollectCorrectly() {
        Collection<String> collection = Collection.of("one", "two", "three");
        Map<Integer, String> result = collection.stream().parallel().collect(Collectors.toMap(s -> s.length(), s -> s));
        Map<Integer, String> expected = Map.of(THREE, "one", THREE, "two", FIVE, "three");
        assertTrue(result.containsSame(expected));
    }

    /**
     * Verifies that collecting a stream produces a modifiable array collection correctly.
     */
    @Test
    public void toModifiableArrayCollectionShouldCollectCorrectly() {
        Collection<String> collection = Collection.of("one", "two", "three");
        ModifiableArrayCollection<String> result =
                collection.stream().collect(Collectors.toModifiableArrayCollection());
        assertTrue(result.containsSame(collection));
    }

    /**
     * Verifies that collecting a stream produces a modifiable collection correctly.
     */
    @Test
    public void toModifiableCollectionShouldCollectCorrectly() {
        Collection<String> collection = Collection.of("one", "two", "three");
        ModifiableCollection<String> result = collection.stream().collect(Collectors.toModifiableCollection());
        assertTrue(result.containsSame(collection));
    }

    /**
     * Verifies that collecting a stream produces a modifiable hash collection correctly.
     */
    @Test
    public void toModifiableHashCollectionShouldCollectCorrectly() {
        Collection<String> collection = Collection.of("one", "two", "three");
        ModifiableHashCollection<String> result = collection.stream().collect(Collectors.toModifiableHashCollection());
        assertTrue(result.containsSame(collection));
    }

    /**
     * Verifies that collecting a stream produces a modifiable hash map correctly.
     */
    @Test
    public void toModifiableHashMapShouldCollectCorrectly() {
        Collection<String> collection = Collection.of("one", "two", "three");
        ModifiableHashMap<Integer, String> result =
                collection.stream().collect(Collectors.toModifiableHashMap(s -> s.length(), s -> s));
        Map<Integer, String> expected = Map.of(THREE, "one", THREE, "two", FIVE, "three");
        assertTrue(result.containsSame(expected));
    }

    /**
     * Verifies that collecting a stream produces a modifiable linked list collection correctly.
     */
    @Test
    public void toModifiableLinkedListCollectionShouldCollectCorrectly() {
        Collection<String> collection = Collection.of("one", "two", "three");
        ModifiableLinkedListCollection<String> result =
                collection.stream().collect(Collectors.toModifiableLinkedListCollection());
        assertTrue(result.containsSame(collection));
    }

    /**
     * Verifies that collecting a stream produces modifiable map correctly.
     */
    @Test
    public void toModifiableMapShouldCollectCorrectly() {
        Collection<String> collection = Collection.of("one", "two", "three");
        ModifiableMap<Integer, String> result =
                collection.stream().collect(Collectors.toModifiableMap(s -> s.length(), s -> s));
        Map<Integer, String> expected = Map.of(THREE, "one", THREE, "two", FIVE, "three");
        assertTrue(result.containsSame(expected));
    }

    /**
     * Verifies that collecting a parallel stream produces modifiable map correctly.
     */
    @Test
    public void toModifiableMapOnParallelStreamShouldCollectCorrectly() {
        Collection<String> collection = Collection.of("one", "two", "three");
        ModifiableMap<Integer, String> result =
                collection.stream().parallel().collect(Collectors.toModifiableMap(s -> s.length(), s -> s));
        Map<Integer, String> expected = Map.of(THREE, "one", THREE, "two", FIVE, "three");
        assertTrue(result.containsSame(expected));
    }

    /**
     * Verifies that collecting a parallel stream produces a modifiable collection correctly.
     */
    @Test
    public void toModifiableCollectionOnParallelStreamShouldCollectCorrectly() {
        Collection<String> collection = Collection.of("one", "two", "three");
        ModifiableCollection<String> result =
                collection.stream().parallel().collect(Collectors.toModifiableCollection());
        assertTrue(result.containsSame(collection));
    }

    /**
     * Verifies that collecting a stream produces a modifiable ordered array collection correctly.
     */
    @Test
    public void toModifiableOrderedArrayCollectionShouldCollectCorrectly() {
        OrderedCollection<String> collection = OrderedCollection.of("one", "two", "three");
        ModifiableOrderedArrayCollection<String> result =
                collection.stream().collect(Collectors.toModifiableOrderedArrayCollection());
        assertTrue(result.containsSame(collection));
    }

    /**
     * Verifies that collecting a stream produces a modifiable ordered collection correctly.
     */
    @Test
    public void toModifiableOrderedCollectionShouldCollectCorrectly() {
        OrderedCollection<String> collection = OrderedCollection.of("one", "two", "three");
        ModifiableOrderedCollection<String> result =
                collection.stream().collect(Collectors.toModifiableOrderedCollection());
        assertTrue(result.containsSame(collection));
    }

    /**
     * Verifies that collecting a parallel stream produces a modifiable ordered collection correctly.
     */
    @Test
    public void toModifiableOrderedCollectionOnParallelStreamShouldCollectCorrectly() {
        OrderedCollection<String> collection = OrderedCollection.of("one", "two", "three");
        ModifiableOrderedCollection<String> result =
                collection.stream().parallel().collect(Collectors.toModifiableOrderedCollection());
        assertTrue(result.containsSame(collection));
    }

    /**
     * Verifies that collecting a stream produces a modifiable ordered linked list collection correctly.
     */
    @Test
    public void toModifiableOrderedLinkedListCollectionShouldCollectCorrectly() {
        OrderedCollection<String> collection = OrderedCollection.of("one", "two", "three");
        ModifiableOrderedLinkedListCollection<String> result =
                collection.stream().collect(Collectors.toModifiableOrderedLinkedListCollection());
        assertTrue(result.containsSame(collection));
    }

    /**
     * Verifies that collecting a stream produces an ordered array collection correctly.
     */
    @Test
    public void toOrderedArrayCollectionShouldCollectCorrectly() {
        OrderedCollection<String> collection = OrderedCollection.of("one", "two", "three");
        OrderedArrayCollection<String> result = collection.stream().collect(Collectors.toOrderedArrayCollection());
        assertTrue(result.containsSame(collection));
    }

    /**
     * Verifies that collecting a stream produces an ordered collection correctly.
     */
    @Test
    public void toOrderedCollectionShouldCollectCorrectly() {
        OrderedCollection<String> collection = OrderedCollection.of("one", "two", "three");
        OrderedCollection<String> result = collection.stream().collect(Collectors.toOrderedCollection());
        assertTrue(result.containsSame(collection));
    }

    /**
     * Verifies that collecting a parallel stream produces an ordered collection correctly.
     */
    @Test
    public void toOrderedCollectionOnParallelStreamShouldCollectCorrectly() {
        OrderedCollection<String> collection = OrderedCollection.of("one", "two", "three");
        OrderedCollection<String> result = collection.stream().parallel().collect(Collectors.toOrderedCollection());
        assertTrue(result.containsSame(collection));
    }

    /**
     * Verifies that collecting a stream produces an ordered linked list collection correctly.
     */
    @Test
    public void toOrderedLinkedListCollectionShouldCollectCorrectly() {
        OrderedCollection<String> collection = OrderedCollection.of("one", "two", "three");
        OrderedLinkedListCollection<String> result =
                collection.stream().collect(Collectors.toOrderedLinkedListCollection());
        assertTrue(result.containsSame(collection));
    }

    /**
     * Verifies that collecting a stream produces an ordered value collection correctly.
     */
    @Test
    public void toOrderedValueCollectionShouldCollectCorrectly() {
        OrderedValueCollection<String> collection = OrderedValueCollection.of("one", "two", "three");
        OrderedValueCollection<String> result = collection.stream().collect(Collectors.toOrderedValueCollection());
        assertEquals(collection, result);
    }

    /**
     * Verifies that collecting a parallel stream produces an ordered value collection correctly.
     */
    @Test
    public void toOrderedValueCollectionOnParallelStreamShouldCollectCorrectly() {
        OrderedValueCollection<String> collection = OrderedValueCollection.of("one", "two", "three");
        OrderedValueCollection<String> result =
                collection.stream().parallel().collect(Collectors.toOrderedValueCollection());
        assertEquals(collection, result);
    }

    /**
     * Verifies that collecting a stream produces an updatable hash map correctly.
     */
    @Test
    public void toUpdatableHashMapShouldCollectCorrectly() {
        Collection<String> collection = Collection.of("one", "two", "three");
        UpdatableHashMap<Integer, String> result =
                collection.stream().collect(Collectors.toUpdatableHashMap(s -> s.length(), s -> s));
        Map<Integer, String> expected = Map.of(THREE, "one", THREE, "two", FIVE, "three");
        assertTrue(result.containsSame(expected));
    }

    /**
     * Verifies that collecting a stream produces an updatable map correctly.
     */
    @Test
    public void toUpdatableMapShouldCollectCorrectly() {
        Collection<String> collection = Collection.of("one", "two", "three");
        UpdatableMap<Integer, String> result =
                collection.stream().collect(Collectors.toUpdatableMap(s -> s.length(), s -> s));
        Map<Integer, String> expected = Map.of(THREE, "one", THREE, "two", FIVE, "three");
        assertTrue(result.containsSame(expected));
    }

    /**
     * Verifies that collecting a parallel stream produces an updatable map correctly.
     */
    @Test
    public void toUpdatableMapOnParallelStreamShouldCollectCorrectly() {
        Collection<String> collection = Collection.of("one", "two", "three");
        UpdatableMap<Integer, String> result =
                collection.stream().parallel().collect(Collectors.toUpdatableMap(s -> s.length(), s -> s));
        Map<Integer, String> expected = Map.of(THREE, "one", THREE, "two", FIVE, "three");
        assertTrue(result.containsSame(expected));
    }

    /**
     * Verifies that collecting a stream produces a value collection correctly.
     */
    @Test
    public void toValueCollectionShouldCollectCorrectly() {
        ValueCollection<String> collection = ValueCollection.of("one", "two", "three");
        ValueCollection<String> result = collection.stream().collect(Collectors.toValueCollection());
        assertEquals(collection, result);
    }

    /**
     * Verifies that collecting a parallel stream produces a value collection correctly.
     */
    @Test
    public void toValueCollectionOnParallelStreamShouldCollectCorrectly() {
        ValueCollection<String> collection = ValueCollection.of("one", "two", "three");
        ValueCollection<String> result = collection.stream().parallel().collect(Collectors.toValueCollection());
        assertEquals(collection, result);
    }
}
