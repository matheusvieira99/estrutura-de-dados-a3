package com.grupoanima.algoritimos.a3;

import java.util.*;

public class AStar {

    public static class Result {
        public List<Node> path;
        public int expanded;
    }

    static class Entry {
        Node node;
        double f, g;

        Entry(Node n, double f, double g) {
            this.node = n;
            this.f = f;
            this.g = g;
        }
    }

    public static Result run(GridGraph g, Node start, Node goal, String htype) {

        PriorityQueue<Entry> open = new PriorityQueue<>(Comparator.comparingDouble(e -> e.f));
        Map<Node, Double> gScore = new HashMap<>();
        Map<Node, Node> parent = new HashMap<>();
        Set<Node> closed = new HashSet<>();

        gScore.put(start, 0.0);
        open.add(new Entry(start, heuristic(start, goal, htype), 0.0));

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

                double tentative = gScore.get(cur) + g.cost(cur, nb);

                if (tentative < gScore.getOrDefault(nb, Double.POSITIVE_INFINITY)) {
                    gScore.put(nb, tentative);
                    parent.put(nb, cur);

                    double f = tentative + heuristic(nb, goal, htype);
                    open.add(new Entry(nb, f, tentative));
                }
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