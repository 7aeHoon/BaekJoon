

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

// 두 수의 합
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    public static void main(String[] args) throws IOException {

        int N = Integer.parseInt(br.readLine());

        int[] arr = new int[N];

        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int X = Integer.parseInt(br.readLine());

        Arrays.sort(arr);

        int left = 0;
        int right = N - 1;
        int answer = 0;

        while (left < right) {
            int sum = arr[left] + arr[right];

            if (sum == X) {
                answer++;
                left++;
                right--;
                continue;
            }

            if (sum < X) {
                left++;
            } else {
                right--;
            }
        }

        System.out.println(answer);
    }
}
