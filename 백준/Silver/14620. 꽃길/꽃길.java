

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

// 꽃길
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    static int N;
    static int answer = Integer.MAX_VALUE;
    static int[][] board;
    static boolean[][] visited;
    static int[] dy = {0, -1, 0, 1, 0};
    static int[] dx = {0, 0, 1, 0, -1};

    public static void main(String[] args) throws IOException {

        N = Integer.parseInt(br.readLine());

        board = new int[N][N];
        visited = new boolean[N][N];

        for (int y = 0; y < N; y++) {
            st = new StringTokenizer(br.readLine());

            for (int x = 0; x < N; x++) {
                board[y][x] = Integer.parseInt(st.nextToken());
            }
        }

        dfs(0, 0, 0);

        System.out.println(answer);
    }

    static void dfs(int start, int depth, int sum) {
        // 이미 갱신할 수치 이상일 경우
        if (sum >= answer) {
            return;
        }

        // 꽃 3개를 모두 심은 경우
        if (depth == 3) {
            answer = Math.min(answer, sum);
            return;
        }

        for (int i = start; i < N * N; i++) {
            // 1차원 인덱스를 2차원 좌표로 변환
            int y = i / N;
            int x = i % N;

            // 가장 자리는 제외
            if (y == 0 || y == N - 1 || x == 0 || x == N - 1) {
                continue;
            }

            // 꽃을 심을 수 있는지 확인
            if (!canPlant(y, x)) {
                continue;
            }

            // 꽃을 심고 비용 계산
            int cost = plant(y, x);

            // 다음 곷을 심을 곳 탐색
            dfs(i + 1, depth + 1, sum + cost);

            // 꽃 제거
            remove(y, x);
        }
    }

    static boolean canPlant(int y, int x) {
        for (int d = 0; d < 5; d++) {
            int ny = y + dy[d];
            int nx = x + dx[d];

            if (visited[ny][nx]) {
                return false;
            }
        }

        return true;
    }

    static int plant(int y, int x) {
        int cost = 0;

        for (int d = 0; d < 5; d++) {
            int ny = y + dy[d];
            int nx = x + dx[d];

            visited[ny][nx] = true;

            cost += board[ny][nx];
        }

        return cost;
    }

    static void remove(int y, int x) {
        for (int d = 0; d < 5; d++) {
            int ny = y + dy[d];
            int nx = x + dx[d];

            visited[ny][nx] = false;
        }
    }
}
