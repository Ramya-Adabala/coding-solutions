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
**Submitted:** 2026-12-06T02:59:54.204Z  

```java
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // Using BufferedReader and StringTokenizer for ultra-fast parsing
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;
        
        StringTokenizer st = new StringTokenizer(line);
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        
        int[][] adjMatrix = new int[n][n];
        
        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            adjMatrix[u - 1][v - 1] = 1;
            adjMatrix[v - 1][u - 1] = 1;
        }
        
        // Accumulate output via StringBuilder to prevent TLE
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                sb.append(adjMatrix[i][j]);
                if (j < n - 1) {
                    sb.append(" ");
                }
            }
            sb.append("\n");
        }
        System.out.print(sb.toString());
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/GRAPHADJM)