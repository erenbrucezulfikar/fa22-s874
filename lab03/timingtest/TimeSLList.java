package timingtest;
import edu.princeton.cs.algs4.Stopwatch;

/**
 * Created by hug.
 */
public class TimeSLList {
    private static void printTimingTable(AList<Integer> Ns, AList<Double> times, AList<Integer> opCounts) {
        System.out.printf("%12s %12s %12s %12s\n", "N", "time (s)", "# ops", "microsec/op");
        System.out.printf("------------------------------------------------------------\n");
        for (int i = 0; i < Ns.size(); i += 1) {
            int N = Ns.get(i);
            double time = times.get(i);
            int opCount = opCounts.get(i);
            double timePerOp = time / opCount * 1e6;
            System.out.printf("%12d %12.2f %12d %12.2f\n", N, time, opCount, timePerOp);
        }
    }

    public static void main(String[] args) {
        timeGetLast();
    }

    public static void timeGetLast() {
        // TODO: YOUR CODE HERE
        // Create an SLList
        SLList SList = new SLList<>();
        AList A = new AList<Integer>();
        AList T = new AList<Double>();
        AList W = new AList<Integer>();
        int[] N = new int[]{1000, 2000, 4000, 8000, 16000, 32000, 64000, 128000};
        int[] O = new int[]{10000, 10000, 10000, 10000, 10000, 10000, 10000, 10000};
        // Adding N items to the SLList
        for (int j = 0; j < N.length - 1; j++) {
            for (int i = 0; i <= N[j]; i++) {
                SList.addLast(i);
            }
            //Adding items to AList for "N" column
            A.addLast(N[j]);

            //Start time
            Stopwatch STime = new Stopwatch();
            //Run getLast 10000 times
            for (int r = 0; r <= 10000; r++) {
                SList.getLast();
            }
            //Stop time and add it to list
            T.addLast(STime.elapsedTime());
        }
        for (int l = 0; l <= O.length - 1; l++) {
            W.addLast(O[l]);
        }
        printTimingTable(A, T, W);
    }
}








