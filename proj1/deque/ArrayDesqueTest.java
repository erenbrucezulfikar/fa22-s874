package deque;

import org.junit.Test;
import static org.junit.Assert.*;


public class ArrayDesqueTest {
    @Test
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
    public void resizeTest() {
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
    public void resizeTest2() {
        ArrayDeque<Integer> ad = new ArrayDeque<>();
        for (int i = 1; i < 20; i++) {
            ad.addLast(i);
        }
        System.out.print(ad);
        ad.removeLast();
        ad.removeLast();
        ad.removeLast();
        ad.removeLast();
        ad.removeLast();
        ad.removeLast();
        ad.removeLast();

        System.out.print(ad);
    }

    @Test
    public void resizeTest3() {
        ArrayDeque<Integer> ad = new ArrayDeque<>();
        for (int i = 1; i < 10; i++) {
            ad.addLast(i);
        }
        for (int i = 10; i < 20; i++) {
            ad.addFirst(i);
        }
        System.out.print(ad);
        ad.removeLast();
        ad.removeLast();
        ad.removeLast();
        ad.removeLast();
        ad.removeLast();
        ad.removeLast();
        ad.removeLast();
        ad.removeLast();
        ad.removeLast();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();
        ad.removeFirst();


        System.out.print(ad);
    }
}
