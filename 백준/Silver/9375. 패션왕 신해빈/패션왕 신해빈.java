

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

// 패션왕 신해빈
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    public static void main(String[] args) throws IOException {

        // 테스트 케이스 수 TC
        int TC = Integer.parseInt(br.readLine());

        for (int i = 0; i < TC; i++) {
            // 가지고 있는 의상의 수 N
            int N = Integer.parseInt(br.readLine());

            if (N == 0) {
                sb.append(0).append("\n");
                continue;
            }

            int answer = 1;

            Map<String, Integer> map = new HashMap<>();

            for (int j = 0; j < N; j++) {
                // 의상의 이름과 의상의 종류가 공백으로 구분되어 주어짐
                st = new StringTokenizer(br.readLine(), " ");
                // 의상의 이름
                String name = st.nextToken();
                // 의상의 종류
                String type = st.nextToken();

                map.put(type, map.getOrDefault(type, 0) + 1);
            }

            for (String type : map.keySet()) {
                answer *= map.get(type) + 1;
            }

            // 아무것도 입지 않는 경우 제거
            answer--;

            sb.append(answer).append("\n");
        }

        System.out.print(sb);
    }
}
