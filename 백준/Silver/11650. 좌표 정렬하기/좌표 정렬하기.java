

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

// 좌표 정렬하기
public class Main {

    public static class Point {
        int x;
        int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    public static void main(String[] args) throws IOException {

        // 평면 위의 점 N개
        int N = Integer.parseInt(br.readLine());

        List<Point> list = new ArrayList<>();

        for (int i = 0; i < N; i++) {
            String[] strings = br.readLine().split(" ");

            int x = Integer.parseInt(strings[0]);
            int y = Integer.parseInt(strings[1]);

            list.add(new Point(x, y));
        }

        Collections.sort(list, (a, b) -> {
            if (a.x != b.x) return Integer.compare(a.x, b.x);
            return Integer.compare(a.y, b.y);
        });

        for (Point p : list) {
            sb.append(p.x + " " + p.y).append("\n");
        }

        System.out.println(sb);
    }
}
