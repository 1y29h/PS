import java.util.*;

public class p012917 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/12917
    // 문자열 내림차순으로 배치하기
    // ----------------------------------------------------------------------

    public String solution(String s) {
        char[] arr = s.toCharArray();
        Arrays.sort(arr);

        return new StringBuilder(new String(arr)).reverse().toString();
    }
}