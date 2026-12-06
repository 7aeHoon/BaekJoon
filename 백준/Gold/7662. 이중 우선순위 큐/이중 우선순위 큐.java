
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.TreeMap;

// 이중 우선순위 큐
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    public static void main(String[] args) throws IOException {

        // 테스트 데이터 T개
        int T = Integer.parseInt(br.readLine());

        // 테스트 수행
        for (int i = 0; i < T; i++) {
            // Q에 적용할 연산 K개
            int K = Integer.parseInt(br.readLine());

            // 이중우선순위 큐
            TreeMap<Integer, Integer> treeMap = new TreeMap<>();

            // 연산 수행
            for (int j = 0; j < K; j++) {
                st = new StringTokenizer(br.readLine());

                // 연산을 나타내는 문자
                String cmd = st.nextToken();
                // 연산할 정수
                int n = Integer.parseInt(st.nextToken());

                switch (cmd) {
                    // 큐에 데이터 삽입
                    case "I":
                        // 해당 키에 대한 값이 있으면 가져오고 없으면 디폴트 값 0
                        treeMap.put(n, treeMap.getOrDefault(n, 0) + 1);
                        break;
                    // 큐에 데이터 삭제
                    case "D":
                        // 삭제할 데이터가 없으면 연산 무시
                        if (treeMap.isEmpty()) break;

                        // 최댓값 삭제
                        if (n == 1) {
                            Integer maxNum = treeMap.lastKey();
                            if (treeMap.get(maxNum) == 1) {
                                treeMap.remove(maxNum);
                            } else {
                                treeMap.put(maxNum, treeMap.get(maxNum) - 1);
                            }
                        }
                        // 최솟값 삭제
                        else {
                            Integer minNum = treeMap.firstKey();
                            if (treeMap.get(minNum) == 1) {
                                treeMap.remove(minNum);
                            } else {
                                treeMap.put(minNum, treeMap.get(minNum) - 1);
                            }
                        }
                        break;
                }
            }

            // Q가 비어있으면 EMPTY 출력
            if (treeMap.isEmpty()) {
                sb.append("EMPTY").append("\n");
            }
            // Q에 남아있는 최댓값과 최솟값을 출력
            else {
                sb.append(treeMap.lastKey()).append(" ").append(treeMap.firstKey()).append("\n");
            }

            // 정답 출력
            System.out.print(sb);
            sb.setLength(0);
        }
    }
}
