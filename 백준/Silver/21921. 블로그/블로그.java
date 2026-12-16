

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

// 블로그
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    public static void main(String[] args) throws IOException {
        st = new StringTokenizer(br.readLine());

        // 블로그를 시작하고 지난 일수 N
        int N = Integer.parseInt(st.nextToken());
        // 방문자를 확인할 연속된 기간 X
        int X = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());

        int[] arr = new int[N];

        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int sum = 0;
        int cnt = 0;
        int maxVisitor = Integer.MIN_VALUE;

        // 최소 윈도우 합 계산
        for (int i = 0; i < X; i++) {
            sum += arr[i];
        }

        if (sum != 0) {
            maxVisitor = sum;
            cnt++;
        }

        for (int i = X; i < N; i++) {
            sum += arr[i];
            sum -= arr[i - X];

            if (maxVisitor < sum) {
                maxVisitor = sum;
                cnt = 1;
            } else if (maxVisitor == sum) {
                cnt++;
            }
        }

        if (maxVisitor == 0) {
            System.out.println("SAD");
        } else {
            System.out.println(maxVisitor);
            System.out.println(cnt);
        }
    }
}
