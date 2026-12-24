

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

// 미로 탐색
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    static int N, M, answer;
    static int[][] board;
    static int[][] visited;
    static int[] dy = {-1, 0, 1, 0};
    static int[] dx = {0, 1, 0, -1};

    static class Point {
        int y;
        int x;

        public Point(int y, int x) {
            this.y = y;
            this.x = x;
        }
    }

    public static void main(String[] args) throws IOException {

        st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        board = new int[N][M];
        visited = new int[N][M];

        for (int i = 0; i < N; i++) {
            String row = br.readLine();

            for (int j = 0; j < M; j++) {
                board[i][j] = row.charAt(j) - '0';
            }
        }

        bfs(0, 0);

        answer = visited[N - 1][M - 1];

        System.out.println(answer);
    }

    static void bfs(int y, int x) {
        Queue<Point> queue = new ArrayDeque<>();

        queue.add(new Point(y, x));
        visited[y][x] = 1;

        while (!queue.isEmpty()) {
            Point cur = queue.poll();

            // 목적지에 도착했을 때
            if (cur.y == N - 1 && cur.x == M - 1) {
                return;
            }

            for (int d = 0; d < 4; d++) {
                int ny = cur.y + dy[d];
                int nx = cur.x + dx[d];

                if (ny < 0 || nx < 0 || ny >= N || nx >= M) continue;
                if (board[ny][nx] == 0 || visited[ny][nx] != 0) continue;

                queue.add(new Point(ny, nx));
                visited[ny][nx] = visited[cur.y][cur.x] + 1;
            }
        }
    }
}
