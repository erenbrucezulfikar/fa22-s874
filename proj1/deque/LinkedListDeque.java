package deque;

public class LinkedListDeque<T> {

    //nested IntNode class
    private class IntNode {
        public T item;
        public IntNode next;
        public IntNode prev;
        public IntNode(T itemT, IntNode nextNode, IntNode prevNode) {
            item = itemT;
            next = nextNode;
            prev = prevNode;
        }
    }
    // class instance variables
    private IntNode sentinel;
    public int size;

    public LinkedListDeque() {
        sentinel = new IntNode(null, null, null);
        sentinel.next = sentinel;
        sentinel.prev = sentinel;
        size = 0;

    }
    // class methods
    public void addFirst(T item) {
        sentinel.next = new IntNode(item, sentinel.next.next, sentinel);
        size += 1;

    }
    public void addLast(T item) {
        sentinel.prev = new IntNode(item, sentinel, sentinel.prev);
        sentinel.prev.prev.next = sentinel.prev;
        size = size + 1;
        }
    public boolean isEmpty() {
        if (sentinel.next == sentinel && sentinel.prev == sentinel) {
            return true;
        } else {
                return false;
            }
    }
    public int size(){
        return size;
    }
    public void printDeque(){
        IntNode copy = sentinel.next;
        while (copy.item != null) {
            System.out.print(copy.item);
            copy = copy.next;
        }
        System.out.println("");
    }
    public T removeFirst(){
        if (isEmpty() == true){
            return null;
        }
        IntNode copy = sentinel.next;
        sentinel.next.next.prev = sentinel;
        sentinel.next = sentinel.next.next;
        size = size - 1;
        return copy.item;
    }
    public T removeLast(){
       if (isEmpty() == true){
           return null;
       }
       T last = sentinel.prev.item;
       sentinel.prev = sentinel.prev.prev;
       sentinel.prev.next = sentinel;
       size = size - 1;
       return last;
    }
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

   public T getRecursive(int index){
        IntNode copy = sentinel.next;
        if (index == 0) {
            return sentinel.next.item;
        }else{
            copy = copy.next;
            return getRecursive( index-1);
        }
   }












}













