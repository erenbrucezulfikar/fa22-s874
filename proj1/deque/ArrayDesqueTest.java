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


}
