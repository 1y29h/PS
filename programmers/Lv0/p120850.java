import java.util.*;

public class p120850 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120850
    // 문자열 정렬하기 (1)
    // ----------------------------------------------------------------------

    public int[] solution(String my_string) {
        int[] answer = new int[my_string.length()];
        int size = 0;

        for (int i = 0; i < my_string.length(); i++) {
            char c = my_string.charAt(i);
            if (c >= '0' && c <= '9') answer[size++] = c - '0';
        }

        answer = Arrays.copyOf(answer, size);
        Arrays.sort(answer);

        return answer;
    }
}