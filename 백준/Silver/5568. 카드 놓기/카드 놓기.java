

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

// 카드 놓기
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    static int N, K;
    static String[] cards;
    static boolean[] visited = new boolean[10];
    static Set<String> set = new HashSet<>();

    public static void main(String[] args) throws IOException {

        N = Integer.parseInt(br.readLine());

        K = Integer.parseInt(br.readLine());

        cards = new String[N];

        for (int i = 0; i < N; i++) {
            cards[i] = br.readLine();
        }

        dfs(0, "");

        System.out.println(set.size());
    }

    static void dfs(int depth, String number) {
        if (depth == K) {
            set.add(number);
            return;
        }

        for (int i = 0; i < N; i++) {
            if (visited[i]) {
                continue;
            }

            visited[i] = true;

            dfs(depth + 1, number + cards[i]);

            visited[i] = false;
        }
    }
}
