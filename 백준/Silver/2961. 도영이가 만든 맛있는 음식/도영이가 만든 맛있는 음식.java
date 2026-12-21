

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

// 도영이가 만든 맛있는 음식
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    // 재료의 개수
    static int N;

    // 주어지는 재료
    static Material[] material = new Material[10];

    // 재료
    static class Material {
        // 신맛
        int sour;
        // 쓴맛
        int bitter;

        public Material(int s, int b) {
            sour = s;
            bitter = b;
        }
    }

    public static void main(String[] args) throws IOException {

        N = Integer.parseInt(br.readLine());

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());

            int sour = Integer.parseInt(st.nextToken());
            int bitter = Integer.parseInt(st.nextToken());

            material[i] = new Material(sour, bitter);
        }

        int answer = Integer.MAX_VALUE;

        // 비트 마스킹
        for (int mask = 1; mask < (1 << N); mask++) {

            int totalSour = 1;
            int totalBitter = 0;

            for (int i = 0; i < N; i++) {
                // i번째 비트가 켜져있는지 확인
                if ((mask & (1 << i)) != 0) {
                    totalSour *= material[i].sour;
                    totalBitter += material[i].bitter;
                }
            }

            answer = Math.min(answer, Math.abs(totalSour - totalBitter));
        }

        System.out.println(answer);
    }
}
