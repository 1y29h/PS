import java.util.*;

public class p012936 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/12936
    // 줄 서는 방법
    // ----------------------------------------------------------------------

    public int[] solution(int n, long k) {
        int[] answer = new int[n];
        ArrayList<Integer> list = new ArrayList<>();
        long factorial = 1;

        for (int i = 1; i <= n; i++) {
            list.add(i);
            factorial *= i;
        }

        for (int i = 0; i < n; i++) {
            factorial /= n - i;

            int num = (int) (k / factorial);
            if (k % factorial != 0) num++;
            k -= factorial * (num - 1);

            answer[i] = list.remove(num - 1);
        }

        return answer;
    }
}