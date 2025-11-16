package com.grupoanima.algoritimos.a3;

import java.io.*;
import java.util.*;

public class Utils {

    public static int[][] readGridFromFile(String path) throws Exception {
        List<int[]> rows = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] s = line.split("\\s+");
                int[] arr = new int[s.length];
                for (int i = 0; i < s.length; i++) arr[i] = Integer.parseInt(s[i]);
                rows.add(arr);
            }
        }
        int[][] grid = new int[rows.size()][rows.get(0).length];
        for (int i=0;i<rows.size();i++) grid[i] = rows.get(i);
        return grid;
    }

    public static double manhattan(Node a, Node b) {
        return Math.abs(a.r - b.r) + Math.abs(a.c - b.c);
    }

    public static double euclidean(Node a, Node b) {
        double dr = a.r - b.r, dc = a.c - b.c;
        return Math.sqrt(dr*dr + dc*dc);
    }

    public static String pathToString(List<Node> path) {
        if (path == null) return "";
        StringBuilder sb = new StringBuilder();
        for (int i=0;i<path.size();i++) {
            sb.append(path.get(i));
            if (i < path.size()-1) sb.append(" -> ");
        }
        return sb.toString();
    }

    public static int computeCost(GridGraph g, List<Node> path) {
        if (path == null || path.size() <= 1) return 0;
        int sum = 0;
        for (int i=1;i<path.size();i++)
            sum += g.cost(path.get(i-1), path.get(i));
        return sum;
    }

    public static void writeOutput(
            String inputFile, String suffix,
            String algoritmo, String heuristica,
            Node origem, Node destino,
            List<Node> path, int cost,
            int expanded, double timeMs
    ) throws Exception {

        String outName = inputFile + suffix;
        PrintWriter pw = new PrintWriter(outName);

        pw.println("ALGORITMO: " + algoritmo);
        pw.println("HEURISTICA: " + (heuristica == null ? "" : heuristica));
        pw.println("ORIGEM: " + origem);
        pw.println("DESTINO: " + destino);
        pw.println("CAMINHO: " + (path == null ? "" : pathToString(path)));
        pw.println("CUSTO: " + (path == null ? "" : cost));
        pw.println("NOS EXPANDIDOS: " + expanded);
        pw.printf("TEMPO (ms): %.4f\n", timeMs);

        pw.close();
    }
}

