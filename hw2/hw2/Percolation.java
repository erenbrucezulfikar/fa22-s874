package hw2;

import edu.princeton.cs.algs4.WeightedQuickUnionUF;

public class Percolation {
    private int n;
    private int numOpen;
    private boolean[][] grid;
    private WeightedQuickUnionUF perc;
    private WeightedQuickUnionUF perco;
    private int vTop;
    private int vBott;

    public Percolation(int N) {
        n = N;
        if (n <= 0) {
            throw new java.lang.IllegalArgumentException();
        }
        grid = new boolean[n][n];
        numOpen = 0;
        perc = new WeightedQuickUnionUF(n * (n + 2));
        perco = new WeightedQuickUnionUF(n * (n + 1));
        vTop = n * n;
        vBott = n * n - 1;
        // remember backwash!
        for (int i = 0; i < n; i++) {
            for (int j = 0; i < n; i++) {
                grid[i][j] = false;
                if (i == 0){
                   perc.union(vTop, xyTo1D(i, j));
                   perco.union(vTop, xyTo1D(i, j));
                }
                if (i == n - 1){
                    perc.union(vTop + 1, xyTo1D(i, j));
            }
        }
    }

    }
    private int xyTo1D(int row, int col) {
        if (row >= n || row < 0 || col >= n || col < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return n * row + col;
    }

    public void open(int row, int col) {
        if (row >= n || row < 0 || col >= n || col < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        if (!grid[row][col]) {
            grid[row][col] = true;
            numOpen += 1;
        }
        if (row < n - 1 && grid[row + 1][col]) {
            perc.union(xyTo1D(row + 1, col), xyTo1D(row, col));
            perco.union(xyTo1D(row + 1, col), xyTo1D(row, col));
        }
        if (row > 0 && grid[row - 1][col]) {
            perc.union(xyTo1D(row - 1, col), xyTo1D(row, col));
            perco.union(xyTo1D(row - 1, col), xyTo1D(row, col));
        }
        if (col < n - 1 && grid[row][col + 1]) {
            perc.union(xyTo1D(row, col + 1), xyTo1D(row, col));
            perco.union(xyTo1D(row, col + 1), xyTo1D(row, col));
        }
        if (col > 0 && grid[row][col - 1]) {
            perc.union(xyTo1D(row, col - 1), xyTo1D(row, col));
            perco.union(xyTo1D(row, col - 1), xyTo1D(row, col));
        }
    }

    public boolean isOpen(int row, int col) {
        if (row >= n || row < 0 || col >= n || col < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return grid[row][col];
    }

    public boolean isFull(int row, int col) {
        if (row >= n || row < 0 || col >= n || col < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        if (perco.connected(xyTo1D(row, col), vTop) && isOpen(row, col)) {
            return true;
        }
        return false;

    }

    public int numberOfOpenSites() {
        return numOpen;
    }

    public boolean percolates() {
        return perc.connected(vTop, vBott);

    }
}

