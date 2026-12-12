
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

// 중앙값 구하기
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st = new StringTokenizer("");

    public static void main(String[] args) throws IOException {

        // 테스트 케이스의 개수 T
        int T = Integer.parseInt(br.readLine());

        // 테스트 수행 반복
        for (int i = 0; i < T; i++) {
            // 수열의 크기 M
            int M = Integer.parseInt(br.readLine());
            // 현재까지 구한 중앙값의 개수
            int medianCnt = 0;

            // 구할 중앙값의 개수 출력
            sb.append((M + 1) / 2).append("\n");

            // 최소 힙
            PriorityQueue<Integer> minHeap = new PriorityQueue<>();
            // 최대 힙
            PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());

            // 수열의 원소 입력 받기
            for (int j = 1; j <= M; j++) {
                // 더 이상 읽을 토큰이 없을 경우
                if (!st.hasMoreTokens()) {
                    // 다시 한 줄의 토큰을 읽기
                    st = new StringTokenizer(br.readLine());
                }

                // 현재 입력 받은 정수
                int num = Integer.parseInt(st.nextToken());

                // 최소 힙과 최대 힙의 사이즈가 같을 경우
                if (minHeap.size() == maxHeap.size()) {
                    if (!minHeap.isEmpty() && minHeap.peek() < num) {
                        maxHeap.add(minHeap.poll());
                        minHeap.add(num);
                    } else {
                        maxHeap.add(num);
                    }
                }
                // 최소 힙과 최대 힙의 사이즈가 다를 경우
                else {
                    if (!maxHeap.isEmpty() && num < maxHeap.peek()) {
                        minHeap.add(maxHeap.poll());
                        maxHeap.add(num);
                    } else {
                        minHeap.add(num);
                    }
                }

                // 홀수번 째 원소일 경우
                if (j % 2 != 0) {
                    // 최대 힙의 루트 노드가 중앙 값
                    sb.append(maxHeap.peek());
                    // 중앙값 개수 증가
                    medianCnt++;

                    // 중앙값 10개마다 또는 마지막 중앙값에서 줄바꿈
                    if (medianCnt % 10 == 0 || j == M) {
                        sb.append('\n');
                    } else {
                        sb.append(' ');
                    }
                }
            }
        }
        System.out.print(sb);
    }
}
