import java.util.*;

public class DFSIterative {
    private Map<Character, List<Character>> graph = new HashMap<>();

    // Add edge to graph
    public void addEdge(char src, char dest) {
        graph.computeIfAbsent(src, k -> new ArrayList<>()).add(dest);
    }

    // Iterative DFS using Stack
    public void dfsIterative(char start) {
        Set<Character> visited = new HashSet<>();
        Stack<Character> stack = new Stack<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            char node = stack.pop();

            if (!visited.contains(node)) {
                System.out.print(node + " ");
                visited.add(node);

                // Add neighbors in reverse to maintain order
                List<Character> neighbors = graph.getOrDefault(node, new ArrayList<>());
                ListIterator<Character> it = neighbors.listIterator(neighbors.size());
                while (it.hasPrevious()) {
                    stack.push(it.previous());
                }
            }
        }
    }

    public static void main(String[] args) {
        DFSIterative dfs = new DFSIterative();

        // Graph representation (Adjacency List)
        dfs.addEdge('A', 'B');
        dfs.addEdge('A', 'C');
        dfs.addEdge('B', 'D');
        dfs.addEdge('B', 'E');
        dfs.addEdge('C', 'F');
        dfs.addEdge('E', 'F');

        System.out.println("DFS (Iterative):");
        dfs.dfsIterative('A');
    }
}
