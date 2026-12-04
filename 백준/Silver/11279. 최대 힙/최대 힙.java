

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

// 최대 힙
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    public static void main(String[] args) throws IOException {

        // 연산의 개수 N
        int N = Integer.parseInt(br.readLine());

        // 최대 힙
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for (int i = 0; i < N; i++) {
            // 연산에 대한 정보 X
            int X = Integer.parseInt(br.readLine());

            // 0일 경우
            if (X == 0) {
                // 힙이 비어있는 경우
                if (maxHeap.isEmpty()) {
                    sb.append(0);
                } else {
                    // 가장 큰 값을 힙에서 제거하고 출력
                    sb.append(maxHeap.poll());
                }
                sb.append("\n");
            }
            // 자연수일 경우
            else {
                // 원소 삽입
                maxHeap.add(X);
            }
        }

        System.out.println(sb);
    }
}
