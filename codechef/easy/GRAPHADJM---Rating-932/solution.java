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
