
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

// N번째 큰 수
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    public static void main(String[] args) throws IOException {

        // N x N 행렬
        int N = Integer.parseInt(br.readLine());

        // 최소힙
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < N; j++) {
                int num = Integer.parseInt(st.nextToken());

                if (minHeap.size() < N) {
                    minHeap.add(num);
                } else {
                    if (minHeap.peek() < num) {
                        minHeap.poll();
                        minHeap.add(num);
                    }
                }
            }
        }

        System.out.println(minHeap.peek());
    }
}
