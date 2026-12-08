import java.util.*;

public class AStar {

    // Class internal untuk menyimpan status A* di Priority Queue
    private static class AStarState implements Comparable<AStarState> {
        String node;
        List<String> path;
        int gCost; 
        int fCost; 

        AStarState(String node, List<String> path, int gCost, int heuristic) {
            this.node = node;
            this.path = path;
            this.gCost = gCost;
            this.fCost = gCost + heuristic;
        }

        @Override
        public int compareTo(AStarState other) {
            if (this.fCost == other.fCost) {
                return this.node.compareTo(other.node);
            }
            return Integer.compare(this.fCost, other.fCost);
        }
    }

    public void search(Graph graph, String start, String goal) {
        PriorityQueue<AStarState> pq = new PriorityQueue<>();
        Set<String> visited = new HashSet<>();
        
        pq.add(new AStarState(start, new ArrayList<>(Arrays.asList(start)), 0, graph.getHeuristic(start)));
        int nodesExplored = 0;

        while (!pq.isEmpty()) {
            AStarState current = pq.poll();
            String node = current.node;

            if (visited.contains(node)) continue;

            visited.add(node);
            nodesExplored++;

            if (node.equals(goal)) {
                System.out.println("Path found : " + String.join(" -> ", current.path)); // [cite: 58]
                System.out.println("Nodes explored : " + nodesExplored); // [cite: 59]
                return;
            }

            for (String neighbor : graph.getNeighbors(node)) {
                if (!visited.contains(neighbor)) {
                    int newGCost = current.gCost + 1; 
                    List<String> newPath = new ArrayList<>(current.path);
                    newPath.add(neighbor);
                    
                    int heuristic = graph.getHeuristic(neighbor);
                    pq.add(new AStarState(neighbor, newPath, newGCost, heuristic));
                }
            }
        }
    }
}