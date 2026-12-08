import java.util.*;

public class DFS {
    
    // Class internal untuk menyimpan status pencarian DFS
    private static class NodeState {
        String node;
        List<String> path;

        NodeState(String node, List<String> path) {
            this.node = node;
            this.path = path;
        }
    }

    public void search(Graph graph, String start, String goal) {
        Stack<NodeState> stack = new Stack<>();
        Set<String> visited = new HashSet<>();
        
        stack.push(new NodeState(start, new ArrayList<>(Arrays.asList(start))));
        int nodesExplored = 0;

        while (!stack.isEmpty()) {
            NodeState current = stack.pop();
            String node = current.node;

            if (!visited.contains(node)) {
                visited.add(node);
                nodesExplored++;

                if (node.equals(goal)) {
                    System.out.println("Path found : " + String.join(" -> ", current.path)); // [cite: 58]
                    System.out.println("Nodes explored : " + nodesExplored); // [cite: 59]
                    return;
                }

                // Ambil tetangga dari Graph
                List<String> neighbors = new ArrayList<>(graph.getNeighbors(node));
                
                // Di-reverse agar C diproses lebih dulu dari B saat di-pop dari stack
                neighbors.sort(Collections.reverseOrder());
                
                for (String neighbor : neighbors) {
                    if (!visited.contains(neighbor)) {
                        List<String> newPath = new ArrayList<>(current.path);
                        newPath.add(neighbor);
                        stack.push(new NodeState(neighbor, newPath));
                    }
                }
            }
        }
    }
}