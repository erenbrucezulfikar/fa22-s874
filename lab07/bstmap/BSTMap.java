package bstmap;

import java.util.Set;
import java.util.Iterator;

public class BSTMap<K extends Comparable<K>, V> implements Map61B<K, V> {
    private Node root;
    private int size;

    private class Node<K, V> {
        private K key;
        private V value;

        public Node left;

        public Node right;

        public Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    public BSTMap() {
        //clear();
        root = null;
        size = 0;

    }

    public Iterator<K> iterator() {
        return null;
    }

    @Override
    public void clear() {
        root = null;
        size = 0;
    }

    @Override
    public boolean containsKey(K key) {
        //lab sol
        return getHelp(root, key) != null;

        //if (size == 0) {
        //  return false;
        //}
        //if (key == root.key) {
        //  return true;
        //} else {
        //  if (key.compareTo(root.key) < 1) {
        //    root = root.left;
        //  return containsKey(key);
        //}
        //if (key.compareTo(root.key) > 1) {
        //  root = root.right;
        //return containsKey(key);
        //}
        //}
        //return false;
    }

    @Override
    public V get(K key) {
        Node ret = getHelp(root, key);
        if (ret == null) {
            return null;
        }
        return (V) ret.value;
    }

    private Node getHelp(Node n, K key) {
        if (n == null) {
            return null;
        }
        int i = key.compareTo(n.key);
        if (i > 0) {
            return getHelp(n.right, key);
        } else if (i < 0) {
            return getHelp(n.left, key);
        } else {
            return n;
        }
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void put(K key, V value) {
        root = putHelp(root, key, value);
    }

    private Node putHelp(Node n, K key, V value) {
        if (n == null) {
            size++;
            return new Node(key, value);
        }
        int comp = key.compareTo(n.key);
        if (comp < 0) {
            n.left = putHelp(n.left, key, value);
        } else if (comp > 0) {
            n.right = putHelp(n.right, key, value);
        } else {
            n.value = value;
        }
        return n;
    }

    @Override
    public Set<K> keySet() {
        throw new UnsupportedOperationException();
    }

    @Override
    public V remove(K key) {
        throw new UnsupportedOperationException();
    }

    @Override
    public V remove(K key, V value) {
        throw new UnsupportedOperationException();
    }

    public void printInOrder() {
        return;
    }
}
