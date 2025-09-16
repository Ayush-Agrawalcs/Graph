import java.util.*;

public class ll {

    static class Edge {
        int s;
        int d;

        Edge(int s, int d) {
            this.s = s;
            this.d = d;
        }
    }

    public static void create(ArrayList<Edge>[] graph, int e, int s) {
        graph[e].add(new Edge(e, s));
    }

    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int v = sc.nextInt();
        ArrayList<Edge>[] graph = (ArrayList<Edge>[]) new ArrayList[v];

        for (int i = 0; i < v; i++) {
            graph[i] = new ArrayList<>();
        }

        int k = sc.nextInt();
        while (k-- > 0) {
            int y = sc.nextInt();
            int u = sc.nextInt();
            create(graph, y, u);
        }

        for (int i = 0; i < graph.length; i++) {
            for (int j = 0; j < graph[i].size(); j++) {
                Edge e = graph[i].get(j);
                System.out.println(e.s + " -> " + e.d);
            }
        }
    }
}
