# GRAPHADJM - Rating 932

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### Graph Implementation - Adjacency Matrix

In this section, we will check out how to implement the adjacency matrix we discussed.

The code given on the right forms the adjacency matrix for the graph given above. Notice how the edges are taken as input and run the code to see the matrix.

### Input Format
- The first line of input will contain two space separated integers $N$ and $M$, denoting the number of nodes and the edges in the graph.
- Then the next $M$ lines contains two numbers $u_i$ and $v_i$ denoting the i-th edge of the Graph.
### Output Format

Output the final adjacency matrix.

### Constraints
- $1 \leq N \leq 2000$
- $0 \leq M \leq N*(N-1)/2$
- $1 \leq u, v (u ≠ v) \leq N$
- The sum of $N$ across all test cases does not exceed $10^5$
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
0 1 1 1 
1 0 1 0 
1 1 0 1 
1 0 1 0
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T02:59:36.445Z  

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(); // Number of nodes
        int m = sc.nextInt(); // Number of edges

        // Create the adjacency matrix
        // All elements are initialized to zero by default
        int[][] adjMatrix = new int[n + 1][n + 1];

        // Take input for all edges
        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();

            // Adding an edge from u to v
            adjMatrix[u][v] = 1; 
            adjMatrix[v][u] = 1;
        }

        // Printing the adjacency matrix
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print(adjMatrix[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/GRAPHADJM)