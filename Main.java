import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {

    static class Edge implements Comparable<Edge> {
        int u, v, w;

        public Edge(int u, int v, int w) {
            this.u = u;
            this.v = v;
            this.w = w;
        }

        @Override
        public int compareTo(Edge other) {
            return this.w - other.w;
        }
    }

    static int[] parent;
    static ArrayList<Edge>[] adj;

    static int find(int i) {
        if (parent[i] == i) return i;
        return parent[i] = find(parent[i]);
    }

    static void union(int i, int j) {
        int rootI = find(i);
        int rootJ = find(j);
        if (rootI != rootJ) {
            parent[rootI] = rootJ;
        }
    }

    static int dfs(int u, int target, int maxW, int p) {
        if (u == target) return maxW;

        for (Edge e : adj[u]) {
            int v = (e.u == u) ? e.v : e.u;
            if (v != p) {
                int res = dfs(v, target, Math.max(maxW, e.w), u);
                if (res != -1) return res;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNext()) return;
        int totalCases = sc.nextInt();

        for (int c = 1; c <= totalCases; c++) {
            int N = sc.nextInt();
            int R = sc.nextInt();

            Edge[] edges = new Edge[R];

            for (int i = 0; i < R; i++) {
                int u = sc.nextInt();
                int v = sc.nextInt();
                int w = sc.nextInt();
                edges[i] = new Edge(u, v, w);
            }

            Arrays.sort(edges);

            parent = new int[N + 1];
            adj = new ArrayList[N + 1];
            for (int i = 1; i <= N; i++) {
                parent[i] = i;
                adj[i] = new ArrayList<>();
            }

            int edgesCount = 0;
            for (Edge e : edges) {
                if (find(e.u) != find(e.v)) {
                    union(e.u, e.v);
                    adj[e.u].add(e);
                    adj[e.v].add(e);
                    edgesCount++;
                }
                if (edgesCount == N - 1) break;
            }

            int Q = sc.nextInt();

            System.out.println("Case " + c);

            for (int i = 0; i < Q; i++) {
                int k = sc.nextInt();
                int t = sc.nextInt();
                System.out.println(dfs(k, t, 0, -1));
            }
            System.out.println();
        }
        sc.close();
    }
}