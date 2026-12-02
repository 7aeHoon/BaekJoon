import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    // 문자의 인덱스와 값을 저장하는 클래스
    static class Pair {
        int index;
        char ch;

        Pair(int index, char ch) {
            this.index = index;
            this.ch = ch;
        }
    }

    public static void main(String[] args) throws IOException {

        String input;

        // EOF에 도달할 때까지 입력받는다.
        while ((input = br.readLine()) != null) {

            st = new StringTokenizer(input);

            String s = st.nextToken();
            String t = st.nextToken();

            // 인덱스 오름차순으로 우선순위를 설정한다.
            PriorityQueue<Pair> pq = new PriorityQueue<>(
                    (a, b) -> Integer.compare(a.index, b.index)
            );

            // 문자열 s의 모든 문자를 저장한다.
            for (int i = 0; i < s.length(); i++) {
                pq.offer(new Pair(i, s.charAt(i)));
            }

            // 문자열 t를 순회하며 일치하는 문자를 제거한다.
            for (int i = 0; i < t.length(); i++) {
                if (pq.isEmpty()) {
                    break;
                }

                if (t.charAt(i) == pq.peek().ch) {
                    pq.poll();
                }
            }

            // 모든 문자를 순서대로 찾았는지 확인한다.
            if (pq.isEmpty()) {
                sb.append("Yes\n");
            } else {
                sb.append("No\n");
            }
        }

        // 누적된 결과를 한 번에 출력한다.
        System.out.print(sb);
    }
}