package com.grupoanima.algoritimos.a3;

public class MeuPrograma {

    public static void main(String[] args) throws Exception {

        if (args.length < 3) {
            System.out.println("Uso: java MeuPrograma <arquivo> \"r,c\" \"r,c\"");
            return;
        }

        String input = args[0];
        Node origem = parseNode(args[1]);
        Node destino = parseNode(args[2]);

        int[][] grid = Utils.readGridFromFile(input);
        GridGraph g = new GridGraph(grid);

        // BFS
        long t0 = System.nanoTime();
        var bfs = BFS.run(g, origem, destino);
        double tMs = (System.nanoTime() - t0) / 1_000_000.0;
        Utils.writeOutput(input, ".bfs", "BFS", "", origem, destino,
                bfs.path, Utils.computeCost(g, bfs.path), bfs.expanded, tMs);

        // DFS
        t0 = System.nanoTime();
        var dfs = DFS.run(g, origem, destino);
        tMs = (System.nanoTime() - t0) / 1_000_000.0;
        Utils.writeOutput(input, ".dfs", "DFS", "", origem, destino,
                dfs.path, Utils.computeCost(g, dfs.path), dfs.expanded, tMs);

        // Dijkstra
        t0 = System.nanoTime();
        var dik = Dijkstra.run(g, origem, destino);
        tMs = (System.nanoTime() - t0) / 1_000_000.0;
        Utils.writeOutput(input, ".dijkstra", "Dijkstra", "", origem, destino,
                dik.path, Utils.computeCost(g, dik.path), dik.expanded, tMs);

        // A* Manhattan
        t0 = System.nanoTime();
        var aMan = AStar.run(g, origem, destino, "manhattan");
        tMs = (System.nanoTime() - t0) / 1_000_000.0;
        Utils.writeOutput(input, ".a.manhattan", "A*", "Manhattan",
                origem, destino, aMan.path, Utils.computeCost(g, aMan.path), aMan.expanded, tMs);

        // A* Euclidiana
        t0 = System.nanoTime();
        var aEuc = AStar.run(g, origem, destino, "euclidiana");
        tMs = (System.nanoTime() - t0) / 1_000_000.0;
        Utils.writeOutput(input, ".a.euclidiana", "A*", "Euclidiana",
                origem, destino, aEuc.path, Utils.computeCost(g, aEuc.path), aEuc.expanded, tMs);

        // Greedy BF Manhattan
        t0 = System.nanoTime();
        var gbsMan = GreedyBestFirst.run(g, origem, destino, "manhattan");
        tMs = (System.nanoTime() - t0) / 1_000_000.0;
        Utils.writeOutput(input, ".gbs.manhattan", "GBS", "Manhattan",
                origem, destino, gbsMan.path, Utils.computeCost(g, gbsMan.path), gbsMan.expanded, tMs);

        // Greedy BF Euclidiana
        t0 = System.nanoTime();
        var gbsEuc = GreedyBestFirst.run(g, origem, destino, "euclidiana");
        tMs = (System.nanoTime() - t0) / 1_000_000.0;
        Utils.writeOutput(input, ".gbs.euclidiana", "GBS", "Euclidiana",
                origem, destino, gbsEuc.path, Utils.computeCost(g, gbsEuc.path), gbsEuc.expanded, tMs);

        System.out.println("Concluído! Arquivos gerados ao lado do arquivo de entrada.");
    }

    private static Node parseNode(String s) {
        s = s.replaceAll("[()\"]", "");
        String[] p = s.split(",");
        return new Node(Integer.parseInt(p[0]), Integer.parseInt(p[1]));
    }
}