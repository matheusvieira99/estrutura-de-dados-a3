package com.grupoanima.algoritimos.a3;

import java.util.*;

public class GreedyBestFirst {

    public static class Result {
        public List<Node> path;
        public int expanded;
    }

    static class Entry {
        Node node;
        double h;
        Entry(Node n, double h) { this.node = n; this.h = h; }
    }

    public static Result run(GridGraph g, Node start, Node goal, String htype) {

        PriorityQueue<Entry> open = new PriorityQueue<>(Comparator.comparingDouble(e -> e.h));
        Map<Node, Node> parent = new HashMap<>();
        Set<Node> closed = new HashSet<>();

        open.add(new Entry(start, heuristic(start, goal, htype)));

        int expanded = 0;
        boolean found = false;

        while (!open.isEmpty()) {
            Entry e = open.poll();
            Node cur = e.node;

            if (closed.contains(cur)) continue;
            closed.add(cur);
            expanded++;

            if (cur.equals(goal)) {
                found = true;
                break;
            }

            for (Node nb : g.neighbors(cur)) {
                if (closed.contains(nb)) continue;
                parent.putIfAbsent(nb, cur);
                open.add(new Entry(nb, heuristic(nb, goal, htype)));
            }
        }

        List<Node> path = null;
        if (found) {
            path = new ArrayList<>();
            Node cur = goal;
            while (!cur.equals(start)) {
                path.add(cur);
                cur = parent.get(cur);
            }
            path.add(start);
            Collections.reverse(path);
        }

        Result r = new Result();
        r.path = path;
        r.expanded = expanded;
        return r;
    }

    private static double heuristic(Node a, Node b, String htype) {
        return htype.equalsIgnoreCase("euclidiana")
                ? Utils.euclidean(a, b)
                : Utils.manhattan(a, b);
    }
}
