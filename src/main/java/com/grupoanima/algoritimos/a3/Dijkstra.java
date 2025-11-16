package com.grupoanima.algoritimos.a3;

import java.util.*;

public class Dijkstra {

    public static class Result {
        public List<Node> path;
        public int expanded;
    }

    static class Entry {
        Node node;
        int dist;
        Entry(Node n, int d) { node=n; dist=d; }
    }

    public static Result run(GridGraph g, Node start, Node goal) {

        PriorityQueue<Entry> pq = new PriorityQueue<>(Comparator.comparingInt(e -> e.dist));
        Map<Node, Integer> dist = new HashMap<>();
        Map<Node, Node> parent = new HashMap<>();
        Set<Node> visited = new HashSet<>();

        pq.add(new Entry(start, 0));
        dist.put(start, 0);

        int expanded = 0;
        boolean found = false;

        while (!pq.isEmpty()) {
            Entry e = pq.poll();
            Node cur = e.node;

            if (visited.contains(cur)) continue;
            visited.add(cur);
            expanded++;

            if (cur.equals(goal)) {
                found = true;
                break;
            }

            for (Node nb : g.neighbors(cur)) {
                int nd = dist.get(cur) + g.cost(cur, nb);
                if (nd < dist.getOrDefault(nb, Integer.MAX_VALUE)) {
                    dist.put(nb, nd);
                    parent.put(nb, cur);
                    pq.add(new Entry(nb, nd));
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
}
