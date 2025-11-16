package com.grupoanima.algoritimos.a3;

import java.util.*;

public class BFS {

    public static class Result {
        public List<Node> path;
        public int expanded;
    }

    public static Result run(GridGraph g, Node start, Node goal) {

        boolean[][] visited = new boolean[g.rows][g.cols];
        Map<Node, Node> parent = new HashMap<>();
        Queue<Node> q = new ArrayDeque<>();

        q.add(start);
        visited[start.r][start.c] = true;

        int expanded = 0;
        boolean found = false;

        while (!q.isEmpty()) {
            Node cur = q.poll();
            expanded++;

            if (cur.equals(goal)) {
                found = true;
                break;
            }

            for (Node nb : g.neighbors(cur)) {
                if (!visited[nb.r][nb.c]) {
                    visited[nb.r][nb.c] = true;
                    parent.put(nb, cur);
                    q.add(nb);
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
