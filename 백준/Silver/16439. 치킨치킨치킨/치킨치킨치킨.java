

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

// 치킨치킨치킨
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    public static void main(String[] args) throws IOException {
        st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[][] matrix = new int[N][M];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < M; j++) {
                matrix[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        // 고리 회원들의 최대 만족도
        int answer = 0;

        // 첫 번째 치킨 종류
        for (int i = 0; i < M; i++) {
            // 두 번째 치킨 종류
            for (int j = i + 1; j < M; j++) {
                // 세 번째 치킨 종류
                for (int k = j + 1; k < M; k++) {
                    // 회원의 만족도를 모두 더한 값
                    int sum = 0;

                    // 고리 회원의 만족도 조회
                    for (int y = 0; y < N; y++) {
                        sum += Math.max(matrix[y][i], Math.max(matrix[y][j], matrix[y][k]));
                    }

                    // 고리 회원들의 최대 만족도 갱신
                    answer = Math.max(answer, sum);
                }
            }
        }

        System.out.println(answer);
    }
}
