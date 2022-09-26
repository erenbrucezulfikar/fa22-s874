package deque;

import java.util.Iterator;

public class LinkedListDeque<T> implements Deque<T>, Iterable<T> {

    public Iterator<T> iterator() {
        return new LinkedListDeque.ArraySetIterator();
    }

    private class ArraySetIterator implements Iterator<T> {
        private int wizPos;

        public ArraySetIterator() {
            wizPos = 0;
        }

        public boolean hasNext() {
            return wizPos < size;
        }

        public T next() {
            T returnItem = get(wizPos);
            wizPos += 1;
            return returnItem;

        }
    }

    //nested IntNode class
    private class IntNode {
        private T item;
        private IntNode next;
        private IntNode prev;

        public IntNode(T itemT, IntNode nextNode, IntNode prevNode) {
            item = itemT;
            next = nextNode;
            prev = prevNode;
        }
    }

    // class instance variables
    private IntNode sentinel;
    private int size;

    public LinkedListDeque() {
        sentinel = new IntNode(null, null, null);
        sentinel.next = sentinel;
        sentinel.prev = sentinel;
        size = 0;

    }

    // class methods
    @Override
    public void addFirst(T item) {
        sentinel.next = new IntNode(item, sentinel.next, sentinel);
        sentinel.next.next.prev = sentinel.next;
        size += 1;

    }

    @Override
    public void addLast(T item) {
        sentinel.prev = new IntNode(item, sentinel, sentinel.prev);
        sentinel.prev.prev.next = sentinel.prev;
        size = size + 1;
    }

    public int size() {
        return size;
    }

    public void printDeque() {
        IntNode copy = sentinel.next;
        while (copy.item != null) {
            System.out.print(copy.item);
            copy = copy.next;
        }
        System.out.println("");
    }
    @Override
    public T removeFirst() {
        if (isEmpty()) {
            return null;
        }
        IntNode copy = sentinel.next;
        sentinel.next.next.prev = sentinel;
        sentinel.next = sentinel.next.next;
        size = size - 1;
        return copy.item;
    }
    @Override
    public T removeLast() {
        if (isEmpty()) {
            return null;
        }
        T last = sentinel.prev.item;
        sentinel.prev = sentinel.prev.prev;
        sentinel.prev.next = sentinel;
        size = size - 1;
        return last;
    }
    @Override
    public T get(int index) {
        IntNode copy = sentinel.next;
        for (int i = 0; i <= index; i++) {
            if (i == index) {
                return copy.item;
            }
            copy = copy.next;
        }
        return null;
    }

    private T recursionHelp(IntNode lnk, int i) {
        if (i == 0) {
            return lnk.item;
        }
        return recursionHelp(lnk.next, i - 1);
    }

    public T getRecursive(int index) {
        if (index > size) {
            return null;
        } else {
            return recursionHelp(sentinel.next, index);
        }
    }
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Deque)) {
            return false;
        }
        if (o == null) {
            return false;
        }
        Deque<T> A = (Deque<T>) o;

        for (int i = 0; i < size(); i++) {
            if (!(A.get(i).equals(get(i)))) {
                return false;
            }

            if (A.size() != size()) {
                return false;
            }
        }
        return true;
    }
    }


















