import java.util.*;

public class p012915 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/12915
    // 문자열 내 마음대로 정렬하기
    // ----------------------------------------------------------------------

    public String[] solution(String[] strings, int n) {
        Arrays.sort(strings, (a, b) -> {
            if (a.charAt(n) == b.charAt(n)) return a.compareTo(b);
            else return a.charAt(n) - b.charAt(n);
        });

        return strings;
    }
}