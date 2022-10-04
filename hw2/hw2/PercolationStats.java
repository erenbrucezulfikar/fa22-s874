package hw2;

import edu.princeton.cs.algs4.StdRandom;
import edu.princeton.cs.algs4.StdStats;

public class PercolationStats {
    private int numOfTrials;
    private int size;
    private double[] res;

    public PercolationStats(int N, int T, PercolationFactory pf) {
        if (N <= 0 || T <= 0) {
            throw new java.lang.IllegalArgumentException();
        }
        numOfTrials = T;
        size = N;
        res = new double[T];
        for (int i = 0; i < T; i++) {
            int open = 0;
            Percolation p = pf.make(size);
            while (!p.percolates()) {
                int x = StdRandom.uniform(0, size);
                int y = StdRandom.uniform(0, size);
                if (!p.isOpen(x, y)) {
                    p.open(x, y);
                    open += 1;
                }
            }
            res[i] = (double) open / (size * size);
        }
    }

    public double mean() {
        return StdStats.mean(res);
    }

    public double stddev() {
        return StdStats.stddev(res);
    }

    public double confidenceLow() {
        return mean() - 1.96 * stddev() / Math.sqrt(numOfTrials);
    }

    public double confidenceHigh() {
        return mean() + 1.96 * stddev() / Math.sqrt(numOfTrials);
    }
}
