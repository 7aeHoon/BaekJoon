

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

// 단어 정렬
public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // 단어의 개수
        int N = Integer.valueOf(br.readLine());

        List<String> list = new ArrayList<>();

        for (int i = 0; i < N; i++) {
            // 단어 입력
            String word = br.readLine();

            list.add(word);
        }

        list = new ArrayList<>(new HashSet<>(list));

        Collections.sort(list, (a, b) -> {
            if (a.length() != b.length()) {
                return Integer.compare(a.length(), b.length());
            }

            return a.compareTo(b);
        });

        StringBuilder sb = new StringBuilder();

        for (String word : list) {
            sb.append(word).append("\n");
        }

        System.out.println(sb);
    }
}
