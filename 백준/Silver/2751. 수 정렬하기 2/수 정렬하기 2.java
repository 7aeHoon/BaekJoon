

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

// 수 정렬하기 2
public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        StringBuilder sb = new StringBuilder();

        // 주어지는 수의 개수
        int N = Integer.parseInt(br.readLine());

        int[] list = new int[N];

        for (int i = 0; i < N; i++) {
            // 정수 입력
            int num = Integer.parseInt(br.readLine());
            list[i] = num;
        }

        Arrays.sort(list);

        for (int i = 0; i < N; i++) {
            sb.append(list[i]).append("\n");
        }

        System.out.println(sb);

    }
}
