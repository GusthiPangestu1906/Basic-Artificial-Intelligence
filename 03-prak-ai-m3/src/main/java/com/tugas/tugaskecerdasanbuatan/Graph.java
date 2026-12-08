import java.util.*;

public class Graph {
    private Map<String, List<String>> adjList;
    private Map<String, Integer> heuristics;

    public Graph() {
        adjList = new HashMap<>();
        heuristics = new HashMap<>();
    }

    // Menambahkan jalur antar node (dua arah)
    public void addEdge(String source, String destination) {
        adjList.putIfAbsent(source, new ArrayList<>());
        adjList.get(source).add(destination);
        
        adjList.putIfAbsent(destination, new ArrayList<>());
        adjList.get(destination).add(source);
    }

    // Menyimpan nilai heuristik (estimasi ke tujuan)
    public void setHeuristic(String node, int value) {
        heuristics.put(node, value);
    }

    // Mengambil tetangga dari suatu node
    public List<String> getNeighbors(String node) {
        return adjList.getOrDefault(node, new ArrayList<>());
    }

    // Mengambil nilai heuristik suatu node
    public int getHeuristic(String node) {
        return heuristics.getOrDefault(node, 0);
    }
}