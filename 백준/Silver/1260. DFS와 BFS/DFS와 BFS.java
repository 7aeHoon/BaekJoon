

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

// DFS와 BFS
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    static int N, M, V;
    static boolean[][] graph;
    static boolean[] visited;

    public static void main(String[] args) throws IOException {

        st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        V = Integer.parseInt(st.nextToken());

        graph = new boolean[N + 1][N + 1];
        visited = new boolean[N + 1];

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());

            int from = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());

            graph[from][to] = true;
            graph[to][from] = true;
        }

        dfs(V);
        System.out.println(sb);

        visited = new boolean[N + 1];
        sb.setLength(0);

        bfs(V);
        System.out.println(sb);
    }

    static void dfs(int start) {
        visited[start] = true;
        sb.append(start).append(" ");

        for (int next = 1; next <= N; next++) {
            if (!graph[start][next] || visited[next]) continue;

            dfs(next);
        }
    }

    static void bfs(int start) {
        Queue<Integer> queue = new ArrayDeque<>();

        queue.add(start);
        visited[start] = true;

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            sb.append(curr).append(" ");

            for (int next = 1; next <= N; next++) {
                if (!graph[curr][next] || visited[next]) continue;
                queue.add(next);
                visited[next] = true;
            }
        }
    }
}
