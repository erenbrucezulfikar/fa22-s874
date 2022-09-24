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
            resizeUp();
            int len = ArrDeq.length - 1;
            nextFirst = len;
            len -= 1;
            ArrDeq[nextFirst] = item;

        }
        if (nextFirst == 0) {
            ArrDeq[nextFirst] = item;
            nextFirst = ArrDeq.length - 1;
            size += 1;
        } else {
            if (nextFirst == ArrDeq.length - 1) {
                int len = ArrDeq.length - 1;
                len -= 1;
                ArrDeq[nextFirst] = item;
                nextFirst = len;
                size += 1;
            } else {
                ArrDeq[nextFirst] = item;
                nextFirst -= 1;
                size += 1;
            }
        }
    }

    private void resizeUp() {
        T[] copy = (T[]) new Object[ArrDeq.length * 2];
        System.arraycopy(ArrDeq, 0, copy, 0, ArrDeq.length);
        nextFirst = ArrDeq.length - 1;
        nextLast = size + 1;
        ArrDeq = copy;
    }

    private void resizeDown(){
        T[] copy = (T[]) new Object[ArrDeq.length / 2];
        System.arraycopy(ArrDeq, 0, copy, (nextFirst + 1), ArrDeq.length);
        nextFirst = ArrDeq.length - 1;
        nextLast = size + 1;
        ArrDeq = copy;
    }

    public void addLast (T item){

        if (size == ArrDeq.length){
            resizeUp();
            ArrDeq[size] = item;
        }else {
        if (nextLast == ArrDeq.length) {
            nextLast = 0;
            ArrDeq[nextLast] = item;
            nextLast += 1;
            size += 1;
        }else {
            ArrDeq[nextLast] = item;
            nextLast += 1;
            size += 1;
        }
        }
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
        if (isEmpty()) {
            return null;
        }
        T first = ArrDeq[nextFirst];
        ArrDeq[nextFirst] = null;
        if ((size - 1) < (ArrDeq.length * 0.25)) {
            resizeDown();
        }

        if (nextFirst == ArrDeq.length - 1) {
            nextFirst = 0;
        } else {
            nextFirst += 1;
        }
        size -= 1;
        return first;
    }



    public T removeLast(){
        if (isEmpty()){
            return null;
        }
        if (nextLast == ArrDeq.length){
            nextLast -= 1;
        }
        T last = ArrDeq[nextLast];
        ArrDeq[nextLast] = null;
        if ((size - 1) < (ArrDeq.length * 0.25)) {
            resizeDown();

        }
        if (nextLast == 0){
            nextLast = ArrDeq.length - 1;
        }else{
            nextLast -= 1;
        }
        size -= 1;
        return last;

    }

   public T get(int index) {
       if (index < 0 || index >= size) {
           return null;
       }
       if (nextLast == 0) {
           return ArrDeq[((nextFirst) + index) % ArrDeq.length];
       }else{
           return ArrDeq[((nextFirst + 1) + index) % ArrDeq.length];
       }
    }

    //public boolean equals(Object o){
     //   if ()

   // }


}
