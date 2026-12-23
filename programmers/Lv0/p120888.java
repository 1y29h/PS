import java.util.*;

public class p120888 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120888
    // 중복된 문자 제거
    // ----------------------------------------------------------------------

    public String solution(String my_string) {
        HashSet<Character> set = new HashSet<>();
        StringBuilder answer = new StringBuilder();

        for (char c : my_string.toCharArray()) {
            if (set.add(c)) answer.append(c);
        }

        return answer.toString();
    }
}