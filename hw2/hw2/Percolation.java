package hw2;

import edu.princeton.cs.algs4.WeightedQuickUnionUF;

public class Percolation {
    private int numOpen;
    private boolean[][] grid;
    private WeightedQuickUnionUF percocet;
    private WeightedQuickUnionUF mpercocet;
    private int vTop;
    private int vBott;
    private int n;

    public Percolation(int N) {
        if (N <= 0) {
            throw new java.lang.IllegalArgumentException();
        }
        n = N;
        grid = new boolean[n][n];
        percocet = new WeightedQuickUnionUF(n * n + 2);
        mpercocet = new WeightedQuickUnionUF(n * n + 1);
        numOpen = 0;
        vTop = n * n;
        vBott = n * n + 1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = false;
            }
        }

    }

    public int xyTo1D(int row, int col) {
        return row * n + col;
    }

    public void open(int row, int col) {
        if (row >= n || row < 0 || col >= n || col < 0) {
            throw new java.lang.IndexOutOfBoundsException();
        }
        if (!(grid[row][col])) {
            grid[row][col] = true;
            numOpen += 1;
            if (row == 0) {
                percocet.union(xyTo1D(row, col), vTop);
                mpercocet.union(xyTo1D(row, col), vTop);
            }
            if (row == n - 1) {
                if (!(percocet.connected(vTop, vBott))) {
                    percocet.union(xyTo1D(row, col), vBott);
                }
            }
        }

        if (isOpen(row, col + 1) && col < n) {
            percocet.union(xyTo1D(row, col), xyTo1D(row, col + 1));
            mpercocet.union(xyTo1D(row, col), xyTo1D(row, col + 1));
        }
        if (isOpen(row, col - 1) && col >= 0) {
            percocet.union(xyTo1D(row, col), xyTo1D(row, col - 1));
            mpercocet.union(xyTo1D(row, col), xyTo1D(row, col - 1));
        }
        if (isOpen(row + 1, col) && row < n) {
            percocet.union(xyTo1D(row, col), xyTo1D(row + 1, col));
            mpercocet.union(xyTo1D(row, col), xyTo1D(row + 1, col));
        }
        if (isOpen(row - 1, col) && row >= 0) {
            percocet.union(xyTo1D(row, col), xyTo1D(row - 1, col));
            mpercocet.union(xyTo1D(row, col), xyTo1D(row - 1, col));
        }
    }


    public boolean isOpen(int row, int col) {
        if (col < n && row < n && row >= 0 && col >= 0) {
            return grid[row][col];
        } else {
            return false;
        }
    }

    public boolean isFull(int row, int col) {
        if (mpercocet.connected(xyTo1D(row, col), vTop)){
            return true;
        }
        return false;
        //if (row >= n || row < 0 || col >= n || col < 0) {
          //  throw new java.lang.IndexOutOfBoundsException();
        //}
        //if (isOpen(row, col)) {
          //  return percocet.connected(xyTo1D(row, col), vTop);
        //}
        //return false;

    }

    public int numberOfOpenSites() {
        return numOpen;
    }

    public boolean percolates() {
        return percocet.connected(vTop, vBott);
    }


}