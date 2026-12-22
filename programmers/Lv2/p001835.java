import java.util.*;

public class p001835 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/1835
    // 단체사진 찍기
    // ----------------------------------------------------------------------

    List<List<Character>> orders = new ArrayList<>();
    char[] friends = {'A', 'C', 'F', 'J', 'M', 'N', 'R', 'T'};

    public void dfs(List<Character> order, boolean[] used) {
        if (order.size() == 8) {
            orders.add(new ArrayList<>(order));
            return;
        }

        for (int i = 0; i < 8; i++) {
            if (used[i]) continue;

            order.add(friends[i]);
            used[i] = true;
            dfs(order, used);
            order.remove(Character.valueOf(friends[i]));
            used[i] = false;
        }
    }

    public int solution(int n, String[] data) {
        dfs(new ArrayList<>(), new boolean[8]);

        for (int i = 0; i < n; i++) {
            char first = data[i].charAt(0);
            char second = data[i].charAt(2);
            char operator = data[i].charAt(3);
            int distance = data[i].charAt(4) - '0';

            for (int k = orders.size() - 1; k >= 0; k--) {
                List<Character> order = orders.get(k);
                int gap = Math.abs(order.indexOf(first) - order.indexOf(second)) - 1;

                if (operator == '=' && gap != distance ||
                        operator == '>' && gap <= distance ||
                        operator == '<' && gap >= distance) orders.remove(k);
            }
        }

        return orders.size();
    }
}