package com.grupoanima.algoritimos.a3;

import java.util.*;

public class GridGraph {
    public final int rows, cols;
    public final int[][] weight;

    public GridGraph(int[][] weight) {
        this.weight = weight;
        this.rows = weight.length;
        this.cols = weight[0].length;
    }

    public boolean inBounds(int r, int c) {
        return r >= 0 && r < rows && c >= 0 && c < cols;
    }

    public boolean passable(int r, int c) {
        return inBounds(r, c) && weight[r][c] > 0;
    }

    public List<Node> neighbors(Node n) {
        List<Node> res = new ArrayList<>();
        int[][] d = {{-1,0}, {1,0}, {0,-1}, {0,1}};
        for (int[] x : d) {
            int nr = n.r + x[0], nc = n.c + x[1];
            if (passable(nr, nc)) res.add(new Node(nr, nc));
        }
        return res;
    }

    public int cost(Node from, Node to) {
        return weight[to.r][to.c];
    }
}

