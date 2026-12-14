
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

// 배열 합치기
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    public static void main(String[] args) throws IOException {

        st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[] A = new int[N];
        int[] B = new int[M];

        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < N; i++) {
            A[i] = Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < M; i++) {
            B[i] = Integer.parseInt(st.nextToken());
        }

        int i = 0;
        int j = 0;

        while (i < N && j < M) {
            if (A[i] <= B[j]) {
                sb.append(A[i]).append(' ');
                i++;
            } else {
                sb.append(B[j]).append(' ');
                j++;
            }
        }

        while (i < N) {
            sb.append(A[i]).append(' ');
            i++;
        }

        while (j < M) {
            sb.append(B[j]).append(' ');
            j++;
        }

        System.out.print(sb);
    }
}
