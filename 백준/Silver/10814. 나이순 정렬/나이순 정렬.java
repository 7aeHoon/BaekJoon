

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.StringTokenizer;

// 나이순 정렬
public class Main {

    public static class Member {
        int index;
        int age;
        String name;

        public Member(int index, int age, String name) {
            this.index = index;
            this.age = age;
            this.name = name;
        }
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        // 온라인 저지 회원의 수
        int N = Integer.parseInt(br.readLine());

        ArrayList<Member> members = new ArrayList<>();

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());

            int age = Integer.parseInt(st.nextToken());
            String name = st.nextToken();

            members.add(new Member(i, age, name));
        }

        Collections.sort(members, (a, b) -> {
            if (a.age != b.age) {
                return Integer.compare(a.age, b.age);
            }

            return Integer.compare(a.index, b.index);
        });

        for (Member member : members) {
            sb.append(member.age).append(" ").append(member.name).append("\n");
        }

        System.out.print(sb);
    }
}
