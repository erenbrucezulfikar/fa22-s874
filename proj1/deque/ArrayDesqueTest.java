package deque;

import org.junit.Test;
import static org.junit.Assert.*;


public class ArrayDesqueTest {


   @Test
    public void test1() {
       ArrayDeque<Integer> arr = new ArrayDeque<>();
       arr.removeFirst();
       arr.addLast(2);
       arr.addLast(3);
       arr.get(0);
       arr.get(1);
       arr.removeFirst();
       arr.addFirst(7);
       arr.addLast(8);
       arr.get(0);
       arr.removeFirst();
       arr.removeFirst();
    }

    @Test
    public void test2() {
        ArrayDeque<Integer> arr = new ArrayDeque<>();
        for(int i = 0; i < 8; i ++) {
            arr.addFirst(i);
        }
        arr.removeFirst();
        arr.removeFirst();
        arr.removeFirst();
    }

    @Test
    public void test26() {
        ArrayDeque<Integer> arr = new ArrayDeque<>();
        for(int i = 0; i < 8; i ++) {
            arr.addFirst(i);
        }
        for(int i = 0; i < 8; i ++) {
            arr.addLast(i);
        }
        arr.removeLast();
        arr.removeLast();
        arr.removeLast();
        arr.removeLast();
        arr.removeLast();
        arr.removeLast();
        arr.removeLast();
        arr.removeLast();
        arr.removeLast();
        arr.removeLast();
        arr.removeFirst();
        arr.removeLast();
    }
    public void addFirstIsEmptyTest() {
        ArrayDeque<Integer> copy = new ArrayDeque<>();
        assertTrue(copy.isEmpty());
        copy.addLast(1);
        copy.addLast(2);
        copy.addLast(3);
        copy.addLast(4);
        copy.addLast(1);
        copy.addLast(2);
        copy.addLast(3);
        copy.addLast(4);
        copy.removeLast();
        copy.removeLast();
        copy.removeLast();
        copy.removeLast();
        copy.removeLast();
        copy.removeLast();


        copy.addLast(copy.get(0));
        copy.addLast(copy.get(1));
        copy.addLast(copy.get(2));
        copy.addLast(copy.get(3));

        copy.get(1);
        copy.get(2);
        copy.get(3);


        copy.removeLast();
        copy.removeLast();
        copy.removeLast();
        copy.removeLast();
        copy.removeLast();
        copy.removeLast();


        copy.addLast(9);
        copy.addLast(9);
        copy.addLast(9);
        copy.addLast(9);
        copy.addLast(9);
        copy.addLast(9);
        copy.addLast(9);


    }

    @Test
    public void resizeTestFirst() {
        ArrayDeque<Integer> ad = new ArrayDeque<>();
        for (int i = 1; i < 20; i++) {
            ad.addFirst(i);
        }
        System.out.print(ad);
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();

        System.out.print(ad);
    }

    @Test
    public void resizeTestLast() {
        ArrayDeque<Integer> ad = new ArrayDeque<>();
        for (int i = 1; i < 20; i++) {
            ad.addLast(i);
        }
        System.out.print(ad);
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.addLast(14);
        ad.addFirst(25);

        System.out.print(ad);
    }

    @Test
    public void getLastThenFirst() {
        ArrayDeque<Integer> ad = new ArrayDeque<>();
        ad.addLast(0);
        ad.addFirst(1);
        ad.addFirst(2);
        ad.removeFirst();
        ad.removeLast();
    }

    @Test
    public void getFirstThenLast() {
        ArrayDeque<Integer> ad = new ArrayDeque<>();
        ad.addFirst(0);
        ad.addLast(1);
        ad.addLast(2);
        ad.removeLast();
        ad.removeFirst();
    }

    @Test
    public void addLastRemoveFirst() {
        ArrayDeque<Integer> ad = new ArrayDeque<>();
        for (int i = 0; i < 10; i++) {
            ad.addLast(i);
        }
        System.out.print(ad);
        ad.removeFirst();
        ad.removeFirst();
        ad.addLast(11);

        System.out.print(ad);
    }

    @Test
    public void addFirstRemoveLast() {
        ArrayDeque<Integer> ad = new ArrayDeque<>();
        for (int i = 0; i < 10; i++) {
            ad.addFirst(i);
        }
        System.out.print(ad);
        ad.removeLast();
        ad.removeLast();
        ad.addFirst(11);

        System.out.print(ad);
    }

    @Test
    public void testAFRL(){
        ArrayDeque<Integer> ad = new ArrayDeque<>();
        ad.addFirst(0);
        ad.addFirst(1);
        ad.addFirst(2);
        ad.isEmpty();
        ad.addFirst(4);
        ad.addFirst(5);
        ad.addFirst(6);
        ad.addFirst(7);
        ad.addFirst(8);
        ad.removeLast();
    }

    @Test
    public void resizeTest4() {
        ArrayDeque<Integer> ad = new ArrayDeque<>();
        for (int i = 1; i < 10; i++) {
            ad.addLast(i);
        }
        for (int j = 0; j < 8; j++) {
            ad.removeLast();
        }
        System.out.print(ad);
    }

    @Test
    public void getTest() {
        ArrayDeque<Integer> ArrayDeque = new ArrayDeque<>();

        ArrayDeque.addLast(0);
        ArrayDeque.get(0);
        ArrayDeque.get(0);
        ArrayDeque.addLast(3);
        ArrayDeque.removeFirst();
        ArrayDeque.removeFirst();
        ArrayDeque.addFirst(6);
        ArrayDeque.removeFirst();
        ArrayDeque.addLast(8);
        ArrayDeque.removeLast();
        ArrayDeque.addLast(10);
        ArrayDeque.addLast(11);
        ArrayDeque.addFirst(12);
        ArrayDeque.addLast(13);
        ArrayDeque.addLast(14);
        ArrayDeque.addFirst(15);
        ArrayDeque.addLast(16);
        ArrayDeque.removeLast();
        ArrayDeque.addFirst(18);
        ArrayDeque.addLast(19);
        ArrayDeque.addLast(20);
        ArrayDeque.get(4);
    }
    @Test
    public void testAddLast() {
        ArrayDeque<Integer> ad = new ArrayDeque<>();
        ad.addLast(1);
        ad.addLast(2);
        ad.addLast(3);
        ad.addLast(4);
        ad.addLast(5);
        ad.addLast(6);
        ad.addLast(7);
        ad.addLast(8);
        ad.addLast(8);
        ad.addLast(7);
        ad.addLast(6);
        ad.addLast(5);
        ad.addLast(4);
        ad.addLast(3);
        ad.addLast(2);
        ad.addLast(1);
        System.out.print(ad);
    }
    @Test
    public void testAddFirst() {
        ArrayDeque<Integer> ad = new ArrayDeque<>();
        //ad.addLast(1);
        ad.addLast(1);
        ad.removeFirst();
        ad.isEmpty();
        ad.addLast(2);
        ad.addLast(3);
        ad.addLast(4);
        ad.addLast(5);
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.isEmpty();
        ad.removeFirst();
        ad.removeFirst();
        ad.addLast(2);
        ad.addLast(3);
        ad.addLast(4);
        ad.addLast(5);
        ad.addLast(2);
        ad.addLast(3);
        ad.addLast(4);
        ad.addLast(5);
        ad.addLast(2);
        ad.addLast(3);
        ad.addLast(4);
        ad.addLast(5);
        ad.isEmpty();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.isEmpty();
        ad.isEmpty();
        ad.removeFirst();
        ad.addLast(6);
        ad.addLast(7);
        ad.isEmpty();
        ad.removeFirst();
        ad.addLast(8);
        ad.isEmpty();
        ad.removeFirst();
        ad.addLast(9);
        ad.addLast(10);
        ad.isEmpty();
        ad.removeFirst();
        ad.addLast(11);
        ad.isEmpty();
        ad.addLast(12);
        ad.isEmpty();
        ad.removeFirst();
        ad.removeFirst();
        ad.isEmpty();
        ad.removeFirst();
        ad.addLast(13);
        ad.isEmpty();
        ad.addLast(14);
        ad.isEmpty();
        ad.removeFirst();
        ad.isEmpty();
        ad.removeFirst();
        ad.addLast(16);
        ad.isEmpty();
        ad.addLast(17);
        ad.isEmpty();
        ad.removeFirst();







        ad.removeFirst();
    }
    @Test
    public void testRemoveFirst() {
        ArrayDeque<Integer> ad = new ArrayDeque<>();
        for (int i = 1; i < 20; i++) {
            ad.addLast(i);
        }
        System.out.print(ad);
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        System.out.print(ad);
        assertEquals(ad.size(), 3);

    }

    @Test
    public void iterTest() {
       ArrayDeque<Integer> deque = new ArrayDeque<>();
       for (int i = 1; i < 10; i++) {
           deque.addLast(i);
       }
       for (int j : deque) {
           System.out.println(j);
       }
    }

    @Test
    public void gayAssTest() {
       ArrayDeque<Integer> deque = new ArrayDeque<>();
       for (int i = 1; i <= 16; i++) {
           deque.addFirst(i);
           deque.addLast(i+1);
       }
       System.out.print(deque);
       for (int j = 0; j < 16; j++) {
           deque.removeFirst();
           deque.removeLast();
       }
    }
}


