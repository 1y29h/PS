import java.util.*;

public class p120911 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120911
    // 문자열 정렬하기 (2)
    // ----------------------------------------------------------------------

    public String solution(String my_string) {
        char[] arr = my_string.toLowerCase().toCharArray();
        Arrays.sort(arr);
        return new String(arr);
    }
}