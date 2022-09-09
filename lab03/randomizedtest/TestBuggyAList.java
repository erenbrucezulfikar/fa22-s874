package randomizedtest;

import edu.princeton.cs.algs4.StdRandom;
import org.junit.Test;
import static org.junit.Assert.*;
import static org.junit.Assert.assertEquals;

/**
 * Created by hug.
 */
public class TestBuggyAList {
    @Test
    public void testThreeAddThreeRemove() {
        AListNoResizing work = new AListNoResizing<Integer>();
        BuggyAList broke = new BuggyAList<Integer>();

        work.addLast(1);
        work.addLast(2);
        work.addLast(3);

        broke.addLast(1);
        broke.addLast(2);
        broke.addLast(3);

        assertEquals(work.size(), broke.size());

        assertEquals(work.removeLast(), broke.removeLast());
        assertEquals(work.removeLast(), broke.removeLast());
        assertEquals(work.removeLast(), broke.removeLast());


    }

    @Test
    public void randomizedTest() {
        AListNoResizing<Integer> L = new AListNoResizing<>();
        BuggyAList M = new BuggyAList<Integer>();

        int N = 5000;
        for (int i = 0; i < N; i += 1) {
            int operationNumber = StdRandom.uniform(0, 4);
            if (operationNumber == 0) {
                // addLast
                int randVal = StdRandom.uniform(0, 100);
                L.addLast(randVal);
                M.addLast(randVal);
            } else if (operationNumber == 1) {
                // size
                int size = L.size();
                int sizze = M.size();
                assertEquals(size, sizze);
            } else if (operationNumber == 2 && L.size() != 0) {
                // getLast
                int randomv = StdRandom.uniform(0, 100);
                Object get = L.getLast();
                Object gett = M.getLast();
                assertEquals(get, gett);
            } else if (operationNumber == 3 && L.size() != 0) {
                // removeLast
                int RAND = StdRandom.uniform(0, 100);
                Object rem = L.removeLast();
                Object remo = M.removeLast();
                assertEquals(rem, remo);
            }
        }
    }
}
