package com.grupoanima.algoritimos.a3;

public class Node {
    public final int r, c;

    public Node(int r, int c) {
        this.r = r;
        this.c = c;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Node)) return false;
        Node n = (Node) o;
        return n.r == r && n.c == c;
    }

    @Override
    public int hashCode() {
        return r * 31 + c;
    }

    @Override
    public String toString() {
        return "(" + r + "," + c + ")";
    }
}
