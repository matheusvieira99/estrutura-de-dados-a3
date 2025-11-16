package com.grupoanima.algoritimos.a3;

import java.util.*;

public class DFS {
    public static class Result {
        public List<Node> path;
        public int expanded;
    }

    public static Result run(GridGraph g, Node start, Node goal) {

        boolean[][] visited = new boolean[g.rows][g.cols];
        Map<Node, Node> parent = new HashMap<>();
        Deque<Node> stack = new ArrayDeque<>();

        stack.push(start);
        visited[start.r][start.c] = true;

        int expanded = 0;
        boolean found = false;

        while (!stack.isEmpty()) {
            Node cur = stack.pop();
            expanded++;

            if (cur.equals(goal)) {
                found = true;
                break;
            }

            for (Node nb : g.neighbors(cur)) {
                if (!visited[nb.r][nb.c]) {
                    visited[nb.r][nb.c] = true;
                    parent.put(nb, cur);
                    stack.push(nb);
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

