import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

// 효율적인 해킹
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    static int N, M;
    static int maxHacking;
    static List<Integer>[] network;
    static int[] visited;
    static int[] counts;

    public static void main(String[] args) throws IOException {

        st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        network = new List[N + 1];
        visited = new int[N + 1];
        counts = new int[N + 1];

        // 인접 리스트 초기화
        for (int i = 1; i <= N; i++) {
            network[i] = new ArrayList<>();
        }

        // 해킹이 전파되는 방향으로 간선 추가
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());

            int A = Integer.parseInt(st.nextToken());
            int B = Integer.parseInt(st.nextToken());

            network[B].add(A);
        }

        // 모든 컴퓨터를 시작점으로 BFS 수행
        for (int i = 1; i <= N; i++) {
            counts[i] = bfs(i);
            maxHacking = Math.max(maxHacking, counts[i]);
        }

        // 최대 해킹 가능 개수를 가진 컴퓨터 탐색
        for (int i = 1; i <= N; i++) {
            if (counts[i] == maxHacking) {
                sb.append(i).append(" ");
            }
        }

        System.out.print(sb);
    }

    public static int bfs(int start) {

        int result = 0;

        Queue<Integer> queue = new ArrayDeque<>();

        queue.offer(start);
        visited[start] = start;

        while (!queue.isEmpty()) {
            int current = queue.poll();

            result++;

            for (int next : network[current]) {

                // 현재 BFS에서 이미 방문한 컴퓨터 제외
                if (visited[next] == start) continue;

                visited[next] = start;
                queue.offer(next);
            }
        }

        return result;
    }
}