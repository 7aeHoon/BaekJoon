

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

// 숨바꼭질
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    static int N, K;
    static int answer;
    static int[] visited;

    public static void main(String[] args) throws IOException {

        st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        visited = new int[100001];

        // 초기 방문하지 않은 좌표를 -1로 설정
        Arrays.fill(visited, -1);

        Queue<Integer> queue = new ArrayDeque<>();

        queue.offer(N);
        visited[N] = 0;

        // BFS 탐색
        while (!queue.isEmpty()) {
            int current = queue.poll();

            // 수빈이가 동생이 있는 좌표에 도착한 경우
            if (current == K) {
                break;
            }

            // 다음 좌표 후보
            int[] next = {current - 1, current + 1, current * 2};

            for (int i = 0; i < 3; i++) {
                if (next[i] < 0 || 100000 < next[i]) continue;
                if (visited[next[i]] != -1) continue;

                queue.offer(next[i]);
                visited[next[i]] = visited[current] + 1;
            }
        }

        // 수빈이가 동생을 찾는 가장 빠른 시간 저장
        answer = visited[K];

        System.out.println(answer);
    }
}
