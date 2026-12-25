

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

// 효율적인 해킹
public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringBuilder sb = new StringBuilder();
    static StringTokenizer st;

    static int N, M;
    static int maxHacking = Integer.MIN_VALUE;
    static List<Integer>[] network;
    static boolean[] visited;
    static List<Computer> computers;

    static class Computer {
        int id;
        int totalHacking;

        public Computer(int id, int totalHacking) {
            this.id = id;
            this.totalHacking = totalHacking;
        }
    }

    public static void main(String[] args) throws IOException {

        st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        network = new List[N + 1];

        for (int i = 1; i <= N; i++) {
            network[i] = new ArrayList<>();
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());

            int A = Integer.parseInt(st.nextToken());
            int B = Integer.parseInt(st.nextToken());

            network[B].add(A);
        }

        computers = new ArrayList<>();

        for (int i = 1; i <= N; i++) {
            // 방문 배열 초기화
            visited = new boolean[N + 1];

            // 현재 컴퓨터가 해킹한 전체 컴퓨터 수
            int totalHacking = bfs(i);
            maxHacking = Math.max(totalHacking, maxHacking);
            computers.add(new Computer(i, totalHacking));
        }

        for (Computer computer : computers) {
            if (computer.totalHacking == maxHacking) {
                sb.append(computer.id).append(" ");
            }
        }

        // 정답 출력
        System.out.print(sb);
    }

    public static int bfs(int start) {
        int result = 0;

        Queue<Integer> queue = new ArrayDeque<>();

        queue.offer(start);
        visited[start] = true;

        while (!queue.isEmpty()) {
            int current = queue.poll();

            result++;

            for(int next: network[current]) {
                if (visited[next]) continue;
                queue.offer(next);
                visited[next] = true;
            }
        }

        return result;
    }
}
