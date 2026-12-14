
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

// 파일 탐색기
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    static int compare(String a, String b) {
        int i = 0;
        int j = 0;

        while (i < a.length() && j < b.length()) {
            char c1 = a.charAt(i);
            char c2 = b.charAt(j);

            // 두 문자 모두 숫자일 경우
            if (Character.isDigit(c1) && Character.isDigit(c2)) {
                int startA = i;
                int startB = j;

                while (i < a.length() && Character.isDigit(a.charAt(i))) {
                    i++;
                }

                while (j < b.length() && Character.isDigit(b.charAt(j))) {
                    j++;
                }

                // 숫자 추출(닫힌 구간, 열린 구간)
                String numA = a.substring(startA, i);
                String numB = b.substring(startB, j);

                int zeroA = 0;
                int zeroB = 0;

                while (zeroA < numA.length() && numA.charAt(zeroA) == '0') {
                    zeroA++;
                }

                while (zeroB < numB.length() && numB.charAt(zeroB) == '0') {
                    zeroB++;
                }

                // 0을 제외한 숫자
                String trimmedA = numA.substring(zeroA);
                String trimmedB = numB.substring(zeroB);

                // 길이가 다른 경우
                if (trimmedA.length() != trimmedB.length()) {
                    // 길이가 작은 것이 앞에
                    return Integer.compare(trimmedA.length(), trimmedB.length());
                }

                // 길이만 같음

                // 0을 제외한 숫자가 다른 경우
                if (!trimmedA.equals(trimmedB)) {
                    return trimmedA.compareTo(trimmedB);
                }

                // 길이와 숫자 모두 같음

                // 0의 개수가 다른 경우
                if (zeroA != zeroB) {
                    return Integer.compare(zeroA, zeroB);
                }

                // 길이, 숫자, 0의 개수 모두 같음
                continue;
            }
            // 하나의 문자만 숫자일 경우
            else if (Character.isDigit(c1) || Character.isDigit(c2)) {
                return Character.isDigit(c1) ? -1 : 1;
            }
            // 두 문자 모두 알파벳일 경우
            else {
                // 알파벳을 소문자로 통일한 문자
                char lower1 = Character.toLowerCase(c1);
                char lower2 = Character.toLowerCase(c2);

                // 서로 다른 알파벳일 경우
                if (lower1 != lower2) {
                    // 사전순
                    return Integer.compare(lower1, lower2);
                }

                // 대소문자만 다른 서로 같은 알파벳일 경우
                if (c1 != c2) {
                    // 대문자 우선
                    return Integer.compare(c1, c2);
                }

                // 대소문자까지 같은 알파벳일 경우
                // 다음 문자 비교
                i++;
                j++;
            }
        }

        return Integer.compare(a.length(), b.length());
    }

    public static void main(String[] args) throws IOException {

        int N = Integer.parseInt(br.readLine());

        String[] arr = new String[N];

        for (int i = 0; i < N; i++) {
            arr[i] = br.readLine();
        }

        Arrays.sort(arr, (a, b) -> compare(a, b));

        for (int i = 0; i < N; i++) {
            sb.append(arr[i]).append("\n");
        }

        System.out.print(sb);
    }
}
