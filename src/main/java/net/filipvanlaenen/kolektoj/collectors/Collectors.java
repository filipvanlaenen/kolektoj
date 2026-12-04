package net.filipvanlaenen.kolektoj.collectors;

import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;
import java.util.stream.Collector.Characteristics;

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
 * A utility class providing various collectors.
 */
public final class Collectors {
    /**
     * A simple implementation of the Collector interface using a record.
     *
     * @param supplier        The supplier for the collector.
     * @param accumulator     The accumulator for the collector.
     * @param combiner        The combiner for the collector.
     * @param finisher        The finisher for the collector.
     * @param characteristics The characteristics of the collector.
     * @param <E>             The type of elements to be collected.
     * @param <A>             The type of the accumulator.
     * @param <R>             The type of the result.
     */
    private record SimpleCollector<E, A, R>(Supplier<A> supplier, BiConsumer<A, E> accumulator,
            BinaryOperator<A> combiner, Function<A, R> finisher, Set<Characteristics> characteristics)
            implements Collector<E, A, R> {
    };

    /**
     * Private constructor to avoid instantiation of this utility class.
     */
    private Collectors() {
    }

    /**
     * Returns a collector that accumulates the input elements into a new
     * {@link net.filipvanlaenen.kolektoj.array.ArrayCollection}.
     *
     * @param <E> The element type.
     * @return A collector to produce a new {@link net.filipvanlaenen.kolektoj.array.ArrayCollection}.
     */
    public static <E> Collector<E, ModifiableCollection<E>, ArrayCollection<E>> toArrayCollection() {
        return toUnorderedCollection(a -> new ArrayCollection(a));
    }

    /**
     * Returns a collector that accumulates the input elements into a new
     * {@link net.filipvanlaenen.kolektoj.Collection}.
     *
     * @param <E> The element type.
     * @return A collector to produce a new {@link net.filipvanlaenen.kolektoj.Collection}.
     */
    public static <E> Collector<E, ModifiableCollection<E>, Collection<E>> toCollection() {
        return toUnorderedCollection(a -> Collection.of(a));
    }

    /**
     * Returns a collector that accumulates the input elements into a new
     * {@link net.filipvanlaenen.kolektoj.hash.HashCollection}.
     *
     * @param <E> The element type.
     * @return A collector to produce a new {@link net.filipvanlaenen.kolektoj.hash.HashCollection}.
     */
    public static <E> Collector<E, ModifiableCollection<E>, HashCollection<E>> toHashCollection() {
        return toUnorderedCollection(a -> new HashCollection(a));
    }

    /**
     * Returns a collector that accumulates the input elements into a new
     * {@link net.filipvanlaenen.kolektoj.hash.HashMap}.
     *
     * @param keyMapper   A mapper mapping an input element to a key.
     * @param valueMapper A mapper mapping an input elements to a value.
     * @param <E>         The input element type.
     * @param <K>         The key type.
     * @param <V>         The value type.
     * @return A collector to produce a new {@link net.filipvanlaenen.kolektoj.hash.HashMap}.
     */
    public static <E, K, V> Collector<E, ModifiableMap<K, V>, HashMap<K, V>> toHashMap(
            final Function<? super E, ? extends K> keyMapper, final Function<? super E, ? extends V> valueMapper) {
        return toUnorderedMap(keyMapper, valueMapper, a -> new HashMap(a));
    }

    /**
     * Returns a collector that accumulates the input elements into a new
     * {@link net.filipvanlaenen.kolektoj.linkedlist.LinkedListCollection}.
     *
     * @param <E> The element type.
     * @return A collector to produce a new {@link net.filipvanlaenen.kolektoj.linkedlist.LinkedListCollection}.
     */
    public static <E> Collector<E, ModifiableCollection<E>, LinkedListCollection<E>> toLinkedListCollection() {
        return toUnorderedCollection(a -> new LinkedListCollection(a));
    }

    /**
     * Returns a collector that accumulates the input elements into a new {@link net.filipvanlaenen.kolektoj.Map}.
     *
     * @param keyMapper   A mapper mapping an input element to a key.
     * @param valueMapper A mapper mapping an input elements to a value.
     * @param <E>         The input element type.
     * @param <K>         The key type.
     * @param <V>         The value type.
     * @return A collector to produce a new {@link net.filipvanlaenen.kolektoj.Map}.
     */
    public static <E, K, V> Collector<E, ModifiableMap<K, V>, Map<K, V>> toMap(
            final Function<? super E, ? extends K> keyMapper, final Function<? super E, ? extends V> valueMapper) {
        return toUnorderedMap(keyMapper, valueMapper, a -> Map.of(a));
    }

    /**
     * Returns a collector that accumulates the input elements into a new
     * {@link net.filipvanlaenen.kolektoj.array.ModifiableArrayCollection}.
     *
     * @param <E> The element type.
     * @return A collector to produce a new {@link net.filipvanlaenen.kolektoj.array.ModifiableArrayCollection}.
     */
    public static <
            E> Collector<E, ModifiableCollection<E>, ModifiableArrayCollection<E>> toModifiableArrayCollection() {
        return toUnorderedCollection(a -> new ModifiableArrayCollection(a));
    }

    /**
     * Returns a collector that accumulates the input elements into a new
     * {@link net.filipvanlaenen.kolektoj.ModifiableCollection}.
     *
     * @param <E> The element type.
     * @return A collector to produce a new {@link net.filipvanlaenen.kolektoj.ModifiableCollection}.
     */
    public static <E> Collector<E, ModifiableCollection<E>, ModifiableCollection<E>> toModifiableCollection() {
        return toUnorderedCollection(a -> ModifiableCollection.of(a));
    }

    /**
     * Returns a collector that accumulates the input elements into a new
     * {@link net.filipvanlaenen.kolektoj.hash.ModifiableHashCollection}.
     *
     * @param <E> The element type.
     * @return A collector to produce a new {@link net.filipvanlaenen.kolektoj.hash.ModifiableHashCollection}.
     */
    public static <E> Collector<E, ModifiableCollection<E>, ModifiableHashCollection<E>> toModifiableHashCollection() {
        return toUnorderedCollection(a -> new ModifiableHashCollection(a));
    }

    /**
     * Returns a collector that accumulates the input elements into a new
     * {@link net.filipvanlaenen.kolektoj.hash.ModifiableHashMap}.
     *
     * @param keyMapper   A mapper mapping an input element to a key.
     * @param valueMapper A mapper mapping an input elements to a value.
     * @param <E>         The input element type.
     * @param <K>         The key type.
     * @param <V>         The value type.
     * @return A collector to produce a new {@link net.filipvanlaenen.kolektoj.hash.ModifiableHashMap}.
     */
    public static <E, K, V> Collector<E, ModifiableMap<K, V>, ModifiableHashMap<K, V>> toModifiableHashMap(
            final Function<? super E, ? extends K> keyMapper, final Function<? super E, ? extends V> valueMapper) {
        return toUnorderedMap(keyMapper, valueMapper, a -> new ModifiableHashMap(a));
    }

    /**
     * Returns a collector that accumulates the input elements into a new
     * {@link net.filipvanlaenen.kolektoj.linkedlist.ModifiableLinkedListCollection}.
     *
     * @param <E> The element type.
     * @return A collector to produce a new
     *         {@link net.filipvanlaenen.kolektoj.linkedlist.ModifiableLinkedListCollection}.
     */
    public static <E> Collector<E, ModifiableCollection<E>,
            ModifiableLinkedListCollection<E>> toModifiableLinkedListCollection() {
        return toUnorderedCollection(a -> new ModifiableLinkedListCollection(a));
    }

    /**
     * Returns a collector that accumulates the input elements into a new
     * {@link net.filipvanlaenen.kolektoj.ModifiableMap}.
     *
     * @param keyMapper   A mapper mapping an input element to a key.
     * @param valueMapper A mapper mapping an input elements to a value.
     * @param <E>         The input element type.
     * @param <K>         The key type.
     * @param <V>         The value type.
     * @return A collector to produce a new {@link net.filipvanlaenen.kolektoj.ModifiableMap}.
     */
    public static <E, K, V> Collector<E, ModifiableMap<K, V>, ModifiableMap<K, V>> toModifiableMap(
            final Function<? super E, ? extends K> keyMapper, final Function<? super E, ? extends V> valueMapper) {
        return toUnorderedMap(keyMapper, valueMapper, a -> ModifiableMap.of(a));
    }

    /**
     * Returns a collector that accumulates the input elements into a new
     * {@link net.filipvanlaenen.kolektoj.array.ModifiableOrderedArrayCollection}.
     *
     * @param <E> The element type.
     * @return A collector to produce a new {@link net.filipvanlaenen.kolektoj.array.ModifiableOrderedArrayCollection}.
     */
    public static <E> Collector<E, ModifiableOrderedCollection<E>,
            ModifiableOrderedArrayCollection<E>> toModifiableOrderedArrayCollection() {
        return toOrderedCollection(a -> new ModifiableOrderedArrayCollection(a));
    }

    /**
     * Returns a collector that accumulates the input elements into a new
     * {@link net.filipvanlaenen.kolektoj.ModifiableOrderedCollection}.
     *
     * @param <E> The element type.
     * @return A collector to produce a new {@link net.filipvanlaenen.kolektoj.ModifiableOrderedCollection}.
     */
    public static <E> Collector<E, ModifiableOrderedCollection<E>,
            ModifiableOrderedCollection<E>> toModifiableOrderedCollection() {
        return toOrderedCollection(a -> ModifiableOrderedCollection.of(a));
    }

    /**
     * Returns a collector that accumulates the input elements into a new
     * {@link net.filipvanlaenen.kolektoj.linkedlist.ModifiableOrderedLinkedListCollection}.
     *
     * @param <E> The element type.
     * @return A collector to produce a new
     *         {@link net.filipvanlaenen.kolektoj.linkedlist.ModifiableOrderedLinkedListCollection}.
     */
    public static <E> Collector<E, ModifiableOrderedCollection<E>,
            ModifiableOrderedLinkedListCollection<E>> toModifiableOrderedLinkedListCollection() {
        return toOrderedCollection(a -> new ModifiableOrderedLinkedListCollection(a));
    }

    /**
     * Returns a collector that accumulates the input elements into a new
     * {@link net.filipvanlaenen.kolektoj.array.OrderedArrayCollection}.
     *
     * @param <E> The element type.
     * @return A collector to produce a new {@link net.filipvanlaenen.kolektoj.array.OrderedArrayCollection}.
     */
    public static <
            E> Collector<E, ModifiableOrderedCollection<E>, OrderedArrayCollection<E>> toOrderedArrayCollection() {
        return toOrderedCollection(a -> new OrderedArrayCollection(a));
    }

    /**
     * Returns a collector that accumulates the input elements into a new
     * {@link net.filipvanlaenen.kolektoj.OrderedCollection}.
     *
     * @param <E> The element type.
     * @return A collector to produce a new {@link net.filipvanlaenen.kolektoj.OrderedCollection}.
     */
    public static <E> Collector<E, ModifiableOrderedCollection<E>, OrderedCollection<E>> toOrderedCollection() {
        return toOrderedCollection(a -> OrderedCollection.of(a));
    }

    /**
     * Returns a collector that accumulates the input elements into a new ordered collection extending
     * {@link net.filipvanlaenen.kolektoj.OrderedCollection}.
     *
     * @param <E>      The element type.
     * @param <C>      The ordered collection type.
     * @param finisher The finisher for the collector.
     * @return A collector to produce a new ordered collection.
     */
    private static <E,
            C extends OrderedCollection<E>> Collector<E, ModifiableOrderedCollection<E>, C> toOrderedCollection(
                    final Function<ModifiableOrderedCollection<E>, C> finisher) {
        return new SimpleCollector<>(ModifiableOrderedLinkedListCollection::new, ModifiableOrderedCollection::addLast,
                (a, b) -> {
                    a.addAllLast(b);
                    return a;
                }, finisher, Set.of());
    }

    /**
     * Returns a collector that accumulates the input elements into a new
     * {@link net.filipvanlaenen.kolektoj.linkedlist.OrderedLinkedListCollection}.
     *
     * @param <E> The element type.
     * @return A collector to produce a new {@link net.filipvanlaenen.kolektoj.linkedlist.OrderedLinkedListCollection}.
     */
    public static <E> Collector<E, ModifiableOrderedCollection<E>,
            OrderedLinkedListCollection<E>> toOrderedLinkedListCollection() {
        return toOrderedCollection(a -> new OrderedLinkedListCollection(a));
    }

    /**
     * Returns a collector that accumulates the input elements into a new
     * {@link net.filipvanlaenen.kolektoj.OrderedValueCollection}.
     *
     * @param <E> The element type.
     * @return A collector to produce a new {@link net.filipvanlaenen.kolektoj.OrderedValueCollection}.
     */
    public static <
            E> Collector<E, ModifiableOrderedCollection<E>, OrderedValueCollection<E>> toOrderedValueCollection() {
        return toOrderedCollection(a -> OrderedValueCollection.of(a));
    }

    /**
     * Returns a collector that accumulates the input elements into a new unordered collection extending
     * {@link net.filipvanlaenen.kolektoj.Collection}.
     *
     * @param <E>      The element type.
     * @param <C>      The collection type.
     * @param finisher The finisher for the collector.
     * @return A collector to produce a new unordered collection.
     */
    private static <E, C extends Collection<E>> Collector<E, ModifiableCollection<E>, C> toUnorderedCollection(
            final Function<ModifiableCollection<E>, C> finisher) {
        return new SimpleCollector<>(ModifiableLinkedListCollection::new, ModifiableCollection::add, (a, b) -> {
            a.addAll(b);
            return a;
        }, finisher, Set.of(Characteristics.UNORDERED));
    }

    /**
     * Returns a collector that accumulates the input elements into a new unordered map extending
     * {@link net.filipvanlaenen.kolektoj.Map}.
     *
     * @param keyMapper   A mapper mapping an input element to a key.
     * @param valueMapper A mapper mapping an input elements to a value.
     * @param <E>         The input element type.
     * @param <K>         The key type.
     * @param <V>         The value type.
     * @param <M>         The map type.
     * @param finisher    The finisher for the collector.
     * @return A collector to produce a new unorderd map.
     */
    private static <E, K, V, M extends Map<K, V>> Collector<E, ModifiableMap<K, V>, M> toUnorderedMap(
            final Function<? super E, ? extends K> keyMapper, final Function<? super E, ? extends V> valueMapper,
            final Function<ModifiableMap<K, V>, M> finisher) {
        return new SimpleCollector<>(ModifiableHashMap::new, (map, element) -> {
            K k = keyMapper.apply(element);
            V v = valueMapper.apply(element);
            map.add(k, v);
        }, (a, b) -> {
            a.addAll(b);
            return a;
        }, finisher, Set.of(Characteristics.UNORDERED));
    }

    /**
     * Returns a collector that accumulates the input elements into a new
     * {@link net.filipvanlaenen.kolektoj.hash.UpdatableHashMap}.
     *
     * @param keyMapper   A mapper mapping an input element to a key.
     * @param valueMapper A mapper mapping an input elements to a value.
     * @param <E>         The input element type.
     * @param <K>         The key type.
     * @param <V>         The value type.
     * @return A collector to produce a new {@link net.filipvanlaenen.kolektoj.hash.UpdatableHashMap}.
     */
    public static <E, K, V> Collector<E, ModifiableMap<K, V>, UpdatableHashMap<K, V>> toUpdatableHashMap(
            final Function<? super E, ? extends K> keyMapper, final Function<? super E, ? extends V> valueMapper) {
        return toUnorderedMap(keyMapper, valueMapper, a -> new UpdatableHashMap(a));
    }

    /**
     * Returns a collector that accumulates the input elements into a new
     * {@link net.filipvanlaenen.kolektoj.UpdatableMap}.
     *
     * @param keyMapper   A mapper mapping an input element to a key.
     * @param valueMapper A mapper mapping an input elements to a value.
     * @param <E>         The input element type.
     * @param <K>         The key type.
     * @param <V>         The value type.
     * @return A collector to produce a new {@link net.filipvanlaenen.kolektoj.UpdatableMap}.
     */
    public static <E, K, V> Collector<E, ModifiableMap<K, V>, UpdatableMap<K, V>> toUpdatableMap(
            final Function<? super E, ? extends K> keyMapper, final Function<? super E, ? extends V> valueMapper) {
        return toUnorderedMap(keyMapper, valueMapper, a -> UpdatableMap.of(a));
    }

    /**
     * Returns a collector that accumulates the input elements into a new
     * {@link net.filipvanlaenen.kolektoj.ValueCollection}.
     *
     * @param <E> The element type.
     * @return A collector to produce a new {@link net.filipvanlaenen.kolektoj.ValueCollection}.
     */
    public static <E> Collector<E, ModifiableCollection<E>, ValueCollection<E>> toValueCollection() {
        return toUnorderedCollection(a -> ValueCollection.of(a));
    }
}
