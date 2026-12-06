# GRAPHMCQ6 - Rating 932

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T03:00:14.875Z  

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

[View on CodeChef](https://www.codechef.com/problems/GRAPHMCQ6)