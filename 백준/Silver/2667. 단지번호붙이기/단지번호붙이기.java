

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

// 단지번호붙이기
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    static int N;
    static int[][] board;
    static boolean[][] visited;
    static int[] dy = {-1, 0, 1, 0};
    static int[] dx = {0, 1, 0, -1};

    // 커스텀 좌표
    static class Point {
        int y;
        int x;

        public Point(int y, int x) {
            this.y = y;
            this.x = x;
        }
    }

    public static void main(String[] args) throws IOException {

        // 지도의 크기
        N = Integer.parseInt(br.readLine());

        // 지도와 방문 배열 초기화
        board = new int[N][N];
        visited = new boolean[N][N];

        // 지도의 집 입력
        for (int i = 0; i < N; i++) {
            // 한 줄 입력
            String input = br.readLine();

            for (int j = 0; j < N; j++) {
                board[i][j] = input.charAt(j) - '0';
            }
        }

        List<Integer> answers = new ArrayList<>();

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                // 집이 없거나 이미 방문한 집인 경우
                if (board[i][j] == 0 || visited[i][j]) continue;
                // 각 단지내의 집의 수를 저장
                answers.add(bfs(i, j));
            }
        }

        // 각 단지내의 집 오른차순 정렬
        answers.sort(Comparator.naturalOrder());

        // 총 단지 수 저장
        sb.append(answers.size()).append("\n");

        // 결과 저장
        for (int answer : answers) {
            sb.append(answer).append("\n");
        }

        // 정답 출력
        System.out.print(sb);
    }

    public static int bfs(int y, int x) {
        int result = 0;
        // 큐
        Queue<Point> queue = new ArrayDeque<>();

        queue.add(new Point(y, x));
        visited[y][x] = true;

        while (!queue.isEmpty()) {
            Point current = queue.poll();

            // 집의 수 증가
            result++;

            for (int d = 0; d < 4; d++) {
                int ny = current.y + dy[d];
                int nx = current.x + dx[d];
                // 영역을 벗어난 경우
                if (ny < 0 || ny >= N || nx < 0 || nx >= N) continue;
                // 집이 아니거나 이미 방문한 집일 경우
                if (board[ny][nx] == 0 || visited[ny][nx]) continue;
                // 다음 집 방문
                queue.add(new Point(ny, nx));
                visited[ny][nx] = true;
            }

        }

        // 가구 내 존재하는 집의 수 반환
        return result;
    }
}
