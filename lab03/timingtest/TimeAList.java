package timingtest;
import edu.princeton.cs.algs4.Stopwatch;

/**
 * Created by hug.
 */
public class TimeAList {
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
        timeAListConstruction();

    }

    public static void timeAListConstruction() {
        // TODO: YOUR CODE HERE
        AList Ns = new AList<Integer>();
        int[] forlist = new int[]{1000, 2000, 4000, 8000, 16000, 32000, 64000, 128000};
        AList times = new AList<Double>();
        for (int i = 1000; i <= 128000; i *= 2) {
            Ns.addLast(i);

        }
        for (int j = 0; j < 8 ; j += 1) {
            AList val = new AList<Integer>();
            Stopwatch SW = new Stopwatch();
            for (int r = 0; r <= forlist[j]; r++){
                val.addLast(r);
            }
            times.addLast(SW.elapsedTime());
        }
        AList opCounts = Ns;

        printTimingTable(Ns, times, opCounts);

    }
}
