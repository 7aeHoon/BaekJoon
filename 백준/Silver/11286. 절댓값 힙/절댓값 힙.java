

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

// 절댓값 힙
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    public static class Tuple {
        int abs;
        int val;

        Tuple(int abs, int val) {
            this.abs = abs;
            this.val = val;
        }
    }

    public static void main(String[] args) throws IOException {

        // 연산의 개수 N
        int N = Integer.parseInt(br.readLine());

        // 최대 힙
        PriorityQueue<Tuple> minHeap = new PriorityQueue<>((a, b) -> {
            if (a.abs != b.abs) {
                return Integer.compare(a.abs, b.abs);
            }
            return Integer.compare(a.val, b.val);
        });

        for (int i = 0; i < N; i++) {
            // 연산에 대한 정보 X
            int X = Integer.parseInt(br.readLine());

            // 0일 경우
            if (X == 0) {
                // 힙이 비어있는 경우
                if (minHeap.isEmpty()) {
                    sb.append(0);
                } else {
                    // 가장 큰 값을 힙에서 제거하고 출력
                    sb.append(minHeap.poll().val);
                }
                sb.append("\n");
            }
            // 자연수일 경우
            else {
                // 원소 삽입
                minHeap.add(new Tuple(Math.abs(X), X));
            }
        }

        System.out.println(sb);

    }
}
