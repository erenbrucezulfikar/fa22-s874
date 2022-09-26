package deque;

import java.util.Iterator;

public class ArrayDeque<T> implements Deque<T>, Iterable<T> {

    public Iterator<T> iterator() {
        return new ArraySetIterator();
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

    // class variables
    private T[] arrdeq;
    private int nextFirst;
    private int first;
    private int last;

    private int nextLast;
    private int size;
    private static final int CAP = 8;
    private static final int NOCAP = 16;

    // constructor
    public ArrayDeque() {
        arrdeq = (T[]) new Object[CAP];
        first = 0;
        last = 0;
        size = 0;
    }

    @Override
    public void addFirst(T item) {
        if (size == arrdeq.length) {
            resizeUp(first);
            first = arrdeq.length - 1;
            last = arrdeq.length / 2 - 1;
        } else if (!isEmpty()) {
            first = ((((first - 1) % arrdeq.length) + arrdeq.length) % arrdeq.length);
        }
        arrdeq[first] = item;
        size++;
    }

    private void resizeUp(int buffer) {
        T[] copy = (T[]) new Object[arrdeq.length * 2];
        for (int i = 0; i < arrdeq.length; i++) {
            copy[i] = arrdeq[(buffer + i) % arrdeq.length];
        }
        arrdeq = copy;
    }

    private void resizeDown() {
        T[] copy = (T[]) new Object[arrdeq.length / 2];
        for (int i = 0; i < arrdeq.length / 2; i++) {
            copy[i] = arrdeq[(i + first) % arrdeq.length];
        }
        first = 0;
        last = copy.length / 2 - 1;
        arrdeq = copy;
    }

    @Override
    public void addLast(T item) {
        if (size == arrdeq.length) {
            resizeUp(last + 1);
            first = 0;
            last = arrdeq.length / 2;
        } else if (!isEmpty()) {
            last = (last + 1) % arrdeq.length;
        }
        arrdeq[last] = item;
        size++;
    }

    public int size() {

        return size;
    }

    public void printDeque() {
        T[] copy = (T[]) new Object[arrdeq.length];
        for (int i = first + 1; i < last; i++) {
            copy[i] = arrdeq[i];
        }
        System.out.print(copy);
    }

    @Override
    public T removeFirst() {
        if (isEmpty()) {
            first = 0;
            last = 0;
            return null;
        }
        int i = NOCAP;
        if (arrdeq.length > i && (size <= arrdeq.length * 0.25)) {
            resizeDown();
        }
        T value = arrdeq[first];
        arrdeq[first] = null;
        size--;
        first = (first + 1) % arrdeq.length;
        if (size == 0) {
            first = 0;
            last = 0;
        }
        return value;
    }

    @Override
    public T removeLast() {
        if (isEmpty()) {
            first = 0;
            last = 0;
            return null;
        }
        int i = NOCAP;
        if (arrdeq.length > i && (size < arrdeq.length * 0.25)) {
            resizeDown();
        }

        T value = arrdeq[last];
        arrdeq[last] = null;
        size--;
        last = ((((last - 1) % arrdeq.length) + arrdeq.length) % arrdeq.length);
        if (size == 0) {
            first = 0;
            last = 0;
        }
        return value;
    }

    @Override
    public T get(int index) {

        return arrdeq[(first + index) % arrdeq.length];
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
