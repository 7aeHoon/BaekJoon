

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

// 치킨 배달
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    public static class Point {
        int y;
        int x;

        public Point(int y, int x) {
            this.y = y;
            this.x = x;
        }
    }

    static int N, M;
    static int answer = Integer.MAX_VALUE;
    static Point[] selected;
    static List<Point> houses = new ArrayList<>();
    static List<Point> chickens = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        // 집과 치킨집의 좌표 입력
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < N; j++) {
                int num = Integer.parseInt(st.nextToken());

                // 집일 경우
                if (num == 1) {
                    houses.add(new Point(i, j));
                }
                // 치킨집일 경우
                else if (num == 2) {
                    chickens.add(new Point(i, j));
                }
            }
        }

        // M개의 치킨집 선택
        selected = new Point[M];

        // M개의 치킨집 선택
        dfs(0, 0);

        // 정답 출력
        System.out.println(answer);
    }

    public static void dfs(int start, int depth) {
        // M개의 치킨집을 선택했을 경우
        if (depth == M) {
            // 도시의 치킨 거리
            int cityChickenDist = 0;

            for (Point house : houses) {
                // 현재 집의 치킨 거리
                int chickenDist = Integer.MAX_VALUE;

                for (Point chicken : selected) {
                    // 집과 치킨집 사이의 거리
                    int dist = Math.abs(chicken.y - house.y) + Math.abs(chicken.x - house.x);
                    // 더 작은 치킨 거리로 갱신
                    chickenDist = Math.min(chickenDist, dist);
                }

                // 도시의 치킨 거리에 치킨 거리를 누적
                cityChickenDist += chickenDist;
            }

            // 도시의 치킨 거리를 더 작은 값으로 갱신
            answer = Math.min(answer, cityChickenDist);

            return;
        }

        // 다음 치킨집 방문
        for (int i = start; i < chickens.size(); i++) {
            selected[depth] = chickens.get(i);
            dfs(i + 1, depth + 1);
        }
    }
}
