import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

// 꽃길
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

static class Point {
    final int y;
    final int x;

    public Point(int y, int x) {
        this.y = y;
        this.x = x;
    }

    // 좌표를 기준으로 동등성 비교
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Point)) return false;

        Point point = (Point) o;

        return y == point.y && x == point.x;
    }

    // 좌표를 기반으로 해시 코드 생성
    @Override
    public int hashCode() {
        return Objects.hash(y, x);
    }
}

    public static void main(String[] args) throws IOException {

        int N = Integer.parseInt(br.readLine());

        int[][] matrix = new int[N][N];

        for (int y = 0; y < N; y++) {
            st = new StringTokenizer(br.readLine());

            for (int x = 0; x < N; x++) {
                matrix[y][x] = Integer.parseInt(st.nextToken());
            }
        }

        List<Point> points = new ArrayList<>();

        for (int y = 0; y < N; y++) {
            for (int x = 0; x < N; x++) {
                points.add(new Point(y, x));
            }
        }

        int answer = Integer.MAX_VALUE;

        for (int i = 0; i < points.size(); i++) {
            for (int j = i + 1; j < points.size(); j++) {
                for (int k = j + 1; k < points.size(); k++) {
                    Set<Point> s = new HashSet<>();

                    s.addAll(getPoints(points.get(i), N));
                    s.addAll(getPoints(points.get(j), N));
                    s.addAll(getPoints(points.get(k), N));

                    if (s.size() != 15) continue;

                    int sum = 0;

                    for (Point p : s) {
                        sum += matrix[p.y][p.x];
                    }

                    answer = Math.min(answer, sum);
                }
            }
        }

        System.out.println(answer);
    }

    public static List<Point> getPoints(Point point, int N) {
        List<Point> points = new ArrayList<>();

        // 기준
        points.add(point);

        int[] dy = {-1, 0, 1, 0};
        int[] dx = {0, 1, 0, -1};

        for (int d = 0; d < 4; d++) {
            int ny = point.y + dy[d];
            int nx = point.x + dx[d];

            if (ny < 0 || ny >= N || nx < 0 || nx >= N) {
                continue;
            }

            points.add(new Point(ny, nx));
        }

        return points;
    }
}
