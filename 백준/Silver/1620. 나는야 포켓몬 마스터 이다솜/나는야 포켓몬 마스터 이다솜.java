

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

// 나는야 포켓몬 마스터 이다솜
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    public static void main(String[] args) throws IOException {
        // 입력
        st = new StringTokenizer(br.readLine());

        // 포켓몬의 개수 N
        int N = Integer.parseInt(st.nextToken());

        // 맞춰야 하는 문제의 개수 M
        int M = Integer.parseInt(st.nextToken());

        Map<Integer, String> numToName = new HashMap<>();
        Map<String, Integer> nameToNum = new HashMap<>();

        for (int i = 1; i <= N; i++) {
            // 포켓몬의 이름
            String name = br.readLine();

            numToName.put(i, name);
            nameToNum.put(name, i);
        }


        for (int i = 0; i < M; i++) {
            // 맞춰야할 문제
            String question = br.readLine();

            try {
                int num = Integer.parseInt(question);

                sb.append(numToName.get(num)).append("\n");
            } catch (NumberFormatException e) {
                sb.append(nameToNum.get(question)).append("\n");
            }
        }

        System.out.println(sb);
    }
}
