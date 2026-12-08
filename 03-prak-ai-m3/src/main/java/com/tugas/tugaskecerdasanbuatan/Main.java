public class Main {
    public static void main(String[] args) {
        // 1. Inisialisasi Graph
        Graph graph = new Graph();
        
        // Membangun peta berdasarkan soal [cite: 51, 52]
        // Karena metode addEdge kita buat dua arah, cukup deklarasikan satu sisi saja
        graph.addEdge("A", "B");
        graph.addEdge("A", "C");
        graph.addEdge("B", "D");
        graph.addEdge("B", "E");
        graph.addEdge("C", "E");
        graph.addEdge("E", "F");

        // 2. Set Nilai Heuristik ke tujuan (F)
        graph.setHeuristic("A", 3);
        graph.setHeuristic("B", 2);
        graph.setHeuristic("C", 2);
        graph.setHeuristic("D", 1);
        graph.setHeuristic("E", 1);
        graph.setHeuristic("F", 0);

        System.out.println("--- Hasil Pencarian Jalur A ke F ---\n");

        // 3. Eksekusi DFS
        System.out.println("[Depth First Search]");
        DFS dfsAlgoritma = new DFS();
        dfsAlgoritma.search(graph, "A", "F");

        System.out.println("\n------------------------------------\n");

        // 4. Eksekusi A* Search
        System.out.println("[A* Search]");
        AStar aStarAlgoritma = new AStar();
        aStarAlgoritma.search(graph, "A", "F");
    }
}