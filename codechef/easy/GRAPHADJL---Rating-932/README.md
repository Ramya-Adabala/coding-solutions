# GRAPHADJL - Rating 932

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Graph Implementation - Adjacency List

In this section, we will check out how to implement the adjacency list we discussed.

The code given on the right forms the adjacency list for the graph given above. Notice how the edges are taken as input and run the code to see the list.

### Input Format
- The first line of input will contain two space separated integers $N$ and $M$, denoting the number of nodes and the edges in the graph.
- Then the next $M$ lines contains two numbers $u_i$ and $v_i$ denoting the i-th edge of the Graph.
### Output Format

Output the final adjacency list.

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
2 4 3
1 3
2 4 1
3 1
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T01:26:56.408Z  

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        
        // Initialize an ArrayList of ArrayLists for 1-based node indexing
        ArrayList<Integer>[] graph = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }
        
        // Read the edges
        for (int i = 0; i < m; i++) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            graph[u].add(v);
            graph[v].add(u);
        }
        
        // Print the adjacency list
        for (int i = 1; i <= n; i++) {
            for (int j : graph[i]) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
        
        scanner.close();
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/GRAPHADJL)