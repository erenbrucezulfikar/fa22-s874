package deque;

public class ArrayDeque<T> {
    // class variables
    private T[] ArrDeq;
    private int nextFirst;
    private int nextLast;
    private int size;

    // constructor
    public ArrayDeque(){
        ArrDeq = (T[]) new Object [8];
        nextFirst = 0;
        nextLast = 0;
        size = 0;
    }

    public void addFirst (T item) {
        if (size == ArrDeq.length) {
            resizeUp((nextFirst + 1) % ArrDeq.length);
            nextLast = size;
            nextFirst = ArrDeq.length - 1;
        }
        ArrDeq[nextFirst] = item;
        size++;
        nextFirst = ((((nextFirst - 1) % ArrDeq.length) + ArrDeq.length) % ArrDeq.length);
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
        int index = 0;
        for (int i = 0; i < ArrDeq.length; i++) {
            if (i == nextLast) {
                nextLast = index;
            }
            if (i == nextFirst) {
                nextFirst = index;
            }
            if (ArrDeq[i] != null) {
                copy[index] = ArrDeq[i];
                index++;
            }
        }
        ArrDeq = copy;
    }

    public void addLast (T item) {
        if (size == ArrDeq.length) {
            resizeUp(nextLast);
            nextLast = size;
        }
        ArrDeq[nextLast] = item;
        size++;
        nextLast = (nextLast + 1) % ArrDeq.length;
    }
    public boolean isEmpty(){
        if (size == 0) {
            return true;
        }else{
            return false;
        }
    }
    public int size(){

        return size;
    }

    public void printDeque(){
        T[] copy = (T[]) new Object[ArrDeq.length];
        for (int i = nextFirst + 1; i < nextLast; i++){
            copy[i] = ArrDeq[i];
        }
        System.out.print(copy);
    }
    public T removeFirst() {

        T first = ArrDeq[nextFirst];
        if (first != null) {
            ArrDeq[nextFirst] = null;
            size -= 1;
            if (nextFirst == ArrDeq.length - 1) {
                nextFirst = 0;
            } else {
                nextFirst++;
            }
            if (size == 0) {
                nextFirst = 0;
                nextLast = 0;
            }
            if (size - 1 < ArrDeq.length * 0.25) {
                resizeDown();
            }
        }
        return first;
    }



    public T removeLast(){
        T last;
        int index = nextLast - 1;
        if (nextLast == 0) {
            index = ArrDeq.length - 1;
        }
        //if (size - 1 < ArrDeq.length * 0.25){
           // resizeDown();
       // }
        last = ArrDeq[index];
        ArrDeq[index] = null;
        nextLast -= 1;
        return last;


        /*if (last != null) {
            ArrDeq[nextLast] = null;
            size -= 1;
            if (nextLast == 0) {
                nextFirst = 0;
            } else {
                nextFirst++;
            }
            if (size == 0) {
                nextFirst = 0;
                nextLast = 0;
            }
            if (size < ArrDeq.length * 0.25) {
                resizeDown();
            }
        }*/
        //return last;
    }

   public T get(int index) {
       if (index < 0 || index >= size) {
           return null;
       }
       if (nextLast == 0) {
           return ArrDeq[((nextFirst) + index) % ArrDeq.length];
       }
       return ArrDeq[((nextFirst) + index) % ArrDeq.length];
   }
}
