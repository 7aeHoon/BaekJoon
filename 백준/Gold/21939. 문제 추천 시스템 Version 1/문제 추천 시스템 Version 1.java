

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

// 문제 추천 시스템 Version 1
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    // 문제
    public static class Problem {
        int num;
        int level;

        public Problem(int num, int level) {
            this.num = num;
            this.level = level;
        }
    }

    public static void main(String[] args) throws IOException {

        // 추천 문제 리스트에 있는 문제의 개수 N
        int N = Integer.parseInt(br.readLine());

        // 최소 힙
        PriorityQueue<Problem> minHeap = new PriorityQueue<>((a, b) -> {
            // 난이도가 낮은 순
            if (a.level != b.level) {
                return Integer.compare(a.level, b.level);
            }
            // 번호가 낮은 순
            return Integer.compare(a.num, b.num);
        });

        // 최대 힙
        PriorityQueue<Problem> maxHeap = new PriorityQueue<>((a, b) -> {
            if (a.level != b.level) {
                // 난이도가 높은 순
                return Integer.compare(b.level, a.level);
            }
            // 번호가 높은 순
            return Integer.compare(b.num, a.num);
        });

        // 해당 문제가 현재 문제 리스트에 있는지 체크하기 위한 배열
        boolean[][] exist = new boolean[100001][101];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());

            // 문제 번호 P
            int P = Integer.parseInt(st.nextToken());
            // 난이도 L
            int L = Integer.parseInt(st.nextToken());

            // 최소 힙과 최대 힙에 추가
            minHeap.add(new Problem(P, L));
            maxHeap.add(new Problem(P, L));

            // [번호 P][난이도 L]은 존재
            exist[P][L] = true;
        }

        // 입력될 명령문의 개수 M
        int M = Integer.parseInt(br.readLine());

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());

            // 명령어
            String cmd = st.nextToken();

            switch (cmd) {
                case "recommend": {
                    int x = Integer.parseInt(st.nextToken());

                    // 가장 어려운 문제의 번호를 출력
                    if (x == 1) {
                        while (!maxHeap.isEmpty() && !exist[maxHeap.peek().num][maxHeap.peek().level]) {
                            maxHeap.poll();
                        }

                        sb.append(maxHeap.peek().num).append("\n");
                    }
                    // 가장 쉬운 문제의 번호를 출력
                    else {
                        while (!minHeap.isEmpty() && !exist[minHeap.peek().num][minHeap.peek().level]) {
                            minHeap.poll();
                        }
                        sb.append(minHeap.peek().num).append("\n");
                    }
                    break;
                }
                case "add": {
                    // 문제 번호 P
                    int P = Integer.parseInt(st.nextToken());
                    // 난이도 L
                    int L = Integer.parseInt(st.nextToken());

                    // 문제를 추가
                    minHeap.add(new Problem(P, L));
                    maxHeap.add(new Problem(P, L));

                    // 해당 문제 P는 존재함
                    // [번호 P][난이도 L]은 존재
                    exist[P][L] = true;

                    break;
                }
                case "solved": {
                    // 문제 번호 P
                    int P = Integer.parseInt(st.nextToken());

                    // 해당 문제 P는 존재하지 않음
                    for (int L = 0; L < 101; L++) {
                        exist[P][L] = false;
                    }

                    break;
                }
            }
        }

        // 정답 출력
        System.out.println(sb);
    }
}
