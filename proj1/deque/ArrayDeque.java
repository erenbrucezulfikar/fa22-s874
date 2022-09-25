package deque;
import java.util.Iterator;

public class ArrayDeque<T> implements Deque<T>, Iterable<T> {

    public Iterator<T> iterator() {
        return new ArraySetIterator();
    }
    private class ArraySetIterator implements Iterator<T>{
        private int wizPos;
        public ArraySetIterator(){

            wizPos = 0;
        }

        public boolean hasNext() {

            return wizPos < size;
        }
        public T next() {
            T returnItem = ArrDeq[wizPos];
            wizPos += 1;
            return returnItem;

        }
    }
    // class variables
    private T[] ArrDeq;
    private int nextFirst;
    private int first;
    private int last;
    private int nextLast;
    private int size;

//    private boolean addedLast;
  //  private boolean addedFirst;

    // constructor
    public ArrayDeque(){
        ArrDeq = (T[]) new Object [8];
        first = 0;
        last = 0;
        //nextFirst = 0;
        //nextLast = 0;
        size = 0;
        //addedFirst = false;
        //addedLast = false;
    }
    public void addFirst (T item) {
        if (size == ArrDeq.length){
            resizeUp(first);
            first = ArrDeq.length - 1;
            last = ArrDeq.length / 2 - 1;
        }
        else if (!isEmpty()){
            first = ((((first - 1) % ArrDeq.length) + ArrDeq.length) % ArrDeq.length);
        }
        ArrDeq[first] = item;
        size++;
        /*if (size == ArrDeq.length) {
            resizeUp((nextFirst + 1) % ArrDeq.length);
            nextLast = size;
            nextFirst = ArrDeq.length - 1;
        }
        if (addedLast && !addedFirst){
            nextFirst = ((((nextFirst - 1) % ArrDeq.length) + ArrDeq.length) % ArrDeq.length);
        }
        addedFirst = true;
        ArrDeq[nextFirst] = item;
        size++;
        nextFirst = ((((nextFirst - 1) % ArrDeq.length) + ArrDeq.length) % ArrDeq.length);*/
    }

    private void resizeUp(int buffer){
        T[] copy = (T[]) new Object[ArrDeq.length * 2];
        for (int i = 0; i < ArrDeq.length; i++) {
            copy[i] = ArrDeq[(buffer + i) % ArrDeq.length];
        }
        ArrDeq = copy;
    }
    private void resizeDown(){
        T[] copy = (T[]) new Object[ArrDeq.length / 2];
        for (int i = 0; i < ArrDeq.length / 2; i++) {
            copy[i] = ArrDeq[(i + first) % ArrDeq.length];
            /*if (i == last) {
                last = index;
            }
            if (i == first) {
                first = index;
            }
            if (ArrDeq[i] != null) {
                copy[index] = ArrDeq[i];
                index++;
            }*/
        }
        first = 0;
        //last = ArrDeq.length / 2;
        last = copy.length / 2 - 1;
        ArrDeq = copy;
    }

    public void addLast (T item) {
        if (size == ArrDeq.length){
            resizeUp(last + 1);
            first = 0;
            last = ArrDeq.length / 2;
        }
        else if (!isEmpty()){
            last = (last + 1) % ArrDeq.length;
        }
        ArrDeq[last] = item;
        size++;
        /*if (size == ArrDeq.length) {
            resizeUp(nextLast);
            nextLast = size;
        }
        if (addedFirst && !addedLast){
            nextLast = (nextLast + 1) % ArrDeq.length;
        }
        addedLast = true;
        ArrDeq[nextLast] = item;
        size++;
        nextLast = (nextLast + 1) % ArrDeq.length;*/
    }
    public int size(){

        return size;
    }

    public void printDeque(){
        T[] copy = (T[]) new Object[ArrDeq.length];
        for (int i = first + 1; i < last; i++){
            copy[i] = ArrDeq[i];
        }
        System.out.print(copy);
    }

    public T removeFirst() {
        if (isEmpty()){
            first = 0;
            last = 0;
            return null;
        }
        if (ArrDeq.length > 16 && (size <= ArrDeq.length * 0.25)){
            resizeDown();
        }
        T value = ArrDeq[first];
        ArrDeq[first] = null;
        size--;
        first = (first + 1) % ArrDeq.length;
        if (size == 0) {
            first = 0;
            last = 0;
        }
        return value;
        /*if (!isEmpty()) {
            if (ArrDeq[nextFirst] != null && addedLast ) {
                nextFirst = ((((nextFirst - 1) % ArrDeq.length) + ArrDeq.length) % ArrDeq.length);
            }
            int index = nextFirst + 1;
            if (index == ArrDeq.length) {
                index = 0;
            }
            T first = ArrDeq[index];
            ArrDeq[index] = null;
            nextFirst = (nextFirst + 1) % ArrDeq.length;
            size--;
            if(size == 0) {
                nextLast = 0;
                nextFirst = 0;
                addedLast = false;
                addedFirst = false;
            }
            return first;
        }

        nextLast = 0;
        nextFirst = 0;
        return null;*/
    }



    public T removeLast(){
        if (isEmpty()){
            first = 0;
            last = 0;
            return null;
        }
        if (ArrDeq.length > 16 && (size < ArrDeq.length * 0.25)){
            resizeDown();
        }

        T value = ArrDeq[last];
        ArrDeq[last] = null;
        size--;
        last = ((((last - 1) % ArrDeq.length) + ArrDeq.length) % ArrDeq.length);
        if (size == 0) {
            first = 0;
            last = 0;
        }
        return value;
        /*if (!isEmpty()) {
            if (ArrDeq[nextLast] != null && addedFirst) {
                nextLast = (nextLast + 1) % ArrDeq.length;
            }
            T last;
            int index = nextLast - 1;
            if (nextLast == 0) {
                index = ArrDeq.length - 1;
            }
            last = ArrDeq[index];
            ArrDeq[index] = null;
            nextLast = ((((nextLast - 1) % ArrDeq.length) + ArrDeq.length) % ArrDeq.length);
            size--;
            if(size == 0) {
                nextLast = 0;
                nextFirst = 0;
                addedLast = false;
                addedFirst = false;
            }
            return last;
        }
        nextLast = 0;
        nextFirst = 0;
        return null;*/
    }
    public T get(int index) {

        return ArrDeq[(first + index) % ArrDeq.length];
    }

}