

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TreeMap;

// 파일 정리
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st = new StringTokenizer("");

    public static void main(String[] args) throws IOException {

        // 파일의 개수 N
        int N = Integer.parseInt(br.readLine());

        // 키를 기준으로 오름차순 정렬을 유지하기 위한 TreeMap 사용
        Map<String, Integer> map = new TreeMap<>();

        for (int i = 0; i < N; i++) {
            // 바탕화면에 있는 파일의 이름
            String fileName = br.readLine();

            String extension = fileName.substring(fileName.lastIndexOf('.') + 1);

            map.put(extension, map.getOrDefault(extension, 0) + 1);
        }

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            sb
                    .append(entry.getKey())
                    .append(" ")
                    .append(entry.getValue())
                    .append("\n");
        }

        System.out.print(sb);
    }
}
