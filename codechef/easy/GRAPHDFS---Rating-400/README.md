# GRAPHDFS - Rating 400

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### DFS on Graph

Now, let's take a deeper look at the DFS.

Depth-First Search (DFS) is a graph traversal algorithm that explores a graph by going as deep as possible along each branch before backtracking. It starts from a source node, explores as far as possible along each branch, and then backtracks.

 **Algorithm Steps:** 

- Start from a source node.
- Visit the current node. Mark it visited using a boolean array/vector.
- Recursively explore each unvisited neighbor.
- If a node has no unvisited neighbors, backtrack to the previous node
### Video Explanation
### Task
- Test the given code in editor with different graph's inputs. Also submit the code.
### Input Format
- The first line of input will contain two space separated integers $N$ and $M$, denoting the number of nodes and edges in the graph.
- The next $M$ lines describe the edges. The $i$-th of these $M$ lines contains two space-separated integers $u_i$ and $v_i$, denoting a bidirectional edge between $u_i$ and $v_i$.
### Sample 1:
Input
Output

```
4 5
1 2
2 3
3 4
1 4
1 3
```

```
 DFS traversal: 1 2 3 4
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T04:17:39.527Z  

```java
import java.util.*;

class Codechef {

    // Function to perform DFS
    private static void dfs(int node, boolean[] visited, List<List<Integer>> adjList) {
        // Mark the current node as visited
        visited[node] = true;
        
        // Process the current node (print or do other operations)
        System.out.print(node + " ");

        // Explore all unvisited neighbors
        for (int neighbor : adjList.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, visited, adjList);
            }
        }
    }

    // Function to initialize DFS and handle disconnected components
    private static void performDFS(int numNodes, List<List<Integer>> adjList) {
        boolean[] visited = new boolean[numNodes + 1];

        // Iterate through all nodes to handle disconnected components
        for (int i = 1; i <= numNodes; ++i) {
            if (!visited[i]) {
                dfs(i, visited, adjList);
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numNodes = scanner.nextInt();
        int numEdges = scanner.nextInt();
        List<List<Integer>> adjList = new ArrayList<>(numNodes + 1);
        
        // Initialize adjacency list
        for (int i = 0; i <= numNodes; i++) {
            adjList.add(new ArrayList<>());
        }

        // Adding edges to the graph
        for (int i = 0; i < numEdges; i++) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            adjList.get(u).add(v);
            adjList.get(v).add(u);
        }

        // Perform DFS
        System.out.print("DFS traversal: ");
        performDFS(numNodes, adjList);

        scanner.close();
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/GRAPHDFS)