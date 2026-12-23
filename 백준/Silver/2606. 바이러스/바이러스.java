

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

// 바이러스
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    static int N, M;
    static int answer;
    static boolean[][] network;
    static boolean[] visited;

    public static void main(String[] args) throws IOException {

        N = Integer.parseInt(br.readLine());
        M = Integer.parseInt(br.readLine());

        network = new boolean[N + 1][N + 1];
        visited = new boolean[N + 1];

        // 두 컴퓨터를 네트워크로 연결
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());

            int from = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());

            network[from][to] = true;
            network[to][from] = true;
        }

        // 큐 선언
        Queue<Integer> queue = new ArrayDeque<>();
        // 1번 컴퓨터부터 시작
        queue.add(1);
        visited[1] = true;

        // BFS 탐색
        while (!queue.isEmpty()) {
            // 현재 탐색 중인 컴퓨터
            int currentComputer = queue.poll();

            for (int i = 1; i <= N; i++) {
                // 두 컴퓨터가 연결되지 않은 경우
                if (!network[currentComputer][i]) continue;
                // 이미 방문한 경우
                if (visited[i]) continue;
                // 큐에 삽입
                queue.add(i);
                visited[i] = true;
                answer++;
            }
        }

        // 정답 출력
        System.out.println(answer);
    }
}
