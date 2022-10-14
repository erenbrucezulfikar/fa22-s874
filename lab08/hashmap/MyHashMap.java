package hashmap;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;

/**
 *  A hash table-backed Map implementation. Provides amortized constant time
 *  access to elements via get(), remove(), and put() in the best case.
 *
 *  Assumes null keys will never be inserted, and does not resize down upon remove().
 *  @author Eren Zulfikar
 */
public class MyHashMap<K, V> implements Map61B<K, V> {

    /**
     * Protected helper class to store key/value pairs
     * The protected qualifier allows subclass access
     */
    protected class Node {
        K key;
        V value;

        Node (K k, V v) {
            key = k;
            value = v;
        }
    }

    /* Instance Variables */
    private final int DEFAULT_INIT_SIZE = 16;
    private final double DEFAULT_LOAD_FACTOR = 0.75;
    private int size;
    private double loadFactor;
    private Collection<Node>[] buckets;
    // You should probably define some more!

    /** Constructors */
    public MyHashMap() {
        buckets = createTable(DEFAULT_INIT_SIZE);
        size = 0;
        loadFactor = DEFAULT_LOAD_FACTOR;
    }
    public MyHashMap(int initialSize) {
        buckets = createTable(initialSize);
        size = 0;
        loadFactor = DEFAULT_LOAD_FACTOR;
    }

    public MyHashMap(int initialSize, double maxLoad) {
        buckets = createTable(initialSize);
        size = 0;
        loadFactor = maxLoad;
    }

    /**
     * MyHashMap constructor that creates a backing array of initialSize.
     * The load factor (# items / # buckets) should always be <= loadFactor
     *
     * @param initialSize initial size of backing array
     * @param maxLoad maximum load factor
     */

    /**
     * Returns a new node to be placed in a hash table bucket
     */
    private Node createNode(K key, V value) {
        return new Node(key, value);
    }

    private Node getNode(K key){
        int i = findBucket(key);
        Collection<Node> bucketList = buckets[i];
        if (bucketList != null){
            for (Node node : bucketList) {
                if (node.key.equals(key)){
                    return node;
                }
            }
        }
        return null;
    }

    private int findBucket(K key, int numBuckets){
        return Math.floorMod(key.hashCode(), numBuckets);
    }

    private int findBucket(K key){
        return findBucket(key, buckets.length);
    }

    /**
     * Returns a data structure to be a hash table bucket
     *
     * The only requirements of a hash table bucket are that we can:
     *  1. Insert items (`add` method)
     *  2. Remove items (`remove` method)
     *  3. Iterate through items (`iterator` method)
     *
     * Each of these methods is supported by java.util.Collection,
     * Most data structures in Java inherit from Collection, so we
     * can use almost any data structure as our buckets.
     *
     * Override this method to use different data structures as
     * the underlying bucket type
     *
     * BE SURE TO CALL THIS FACTORY METHOD INSTEAD OF CREATING YOUR
     * OWN BUCKET DATA STRUCTURES WITH THE NEW OPERATOR!
     */
    protected Collection<Node> createBucket() {
        return new LinkedList<>();
    }

    public void clear(){
        buckets = createTable(DEFAULT_INIT_SIZE);
        size = 0;
    }

    public int size(){
        return size;
    }

    /**
     * Returns a table to back our hash table. As per the comment
     * above, this table can be an array of Collection objects
     *
     * BE SURE TO CALL THIS FACTORY METHOD WHEN CREATING A TABLE SO
     * THAT ALL BUCKET TYPES ARE OF JAVA.UTIL.COLLECTION
     *
     * @param tableSize the size of the table to create
     */
    private Collection<Node>[] createTable(int tableSize) {
        return new Collection[tableSize];
    }

    // TODO: Implement the methods of the Map61B Interface below
    // Your code won't compile until you do so!
    /**
     * Your implementation hashmap.MyHashMap should implement this interface. To do so,
     * append "implements hashmap.Map61B<K, V>" to the end of your "public class..."
     * declaration, though you can use other formal type parameters if you'd like.
     */
        /** Removes all of the mappings from this map. */


        /** Returns true if this map contains a mapping for the specified key. */
        /**
         * Returns the value to which the specified key is mapped, or null if this
         * map contains no mapping for the key.
         */


        public V get(K key){
            Node node = getNode(key);
            if (node == null){
                return null;
            }
            return node.value;
        }

        /** Returns the number of key-value mappings in this map. */


        /**
         * Associates the specified value with the specified key in this map.
         * If the map previously contained a mapping for the key,
         * the old value is replaced.
         */
        private void rebucket(int targetSize){
            Collection<Node>[] newBuckets = createTable(targetSize);
            for (Collection<Node> c : this.buckets){
                if (c == null) {
                    continue;
                }
                for (Node n : c){
                    K key = n.key;
                    int idx = findBucket(key, newBuckets.length);
                    if (newBuckets[idx] == null){
                        newBuckets[idx] = createBucket();
                    }
                    newBuckets[idx].add(getNode(key));
                }
            }
            buckets = newBuckets;
        }
        public void put(K key, V value){
            Node node = getNode(key);
            if (node != null){
                node.value = value;
                return;
            }
            if (((double) size) / buckets.length > loadFactor){
                rebucket(buckets.length * 2);
            }
            size++;
            int idx = findBucket(key);
            Collection<Node> bucketList = buckets[idx];
            if (bucketList == null) {
                bucketList = createBucket();
                buckets[idx] = bucketList;
            }
            bucketList.add(createNode(key, value));
        }

        public boolean containsKey(K key){
            return getNode(key) != null;
        }

        public Set<K> keySet(){
            throw new UnsupportedOperationException();
        }
        public V remove(K key){
            throw new UnsupportedOperationException();
        }

        public V remove(K key, V value){
        throw new UnsupportedOperationException();
    }
        public Iterator<K> iterator(){
            throw new UnsupportedOperationException();
        }









}
