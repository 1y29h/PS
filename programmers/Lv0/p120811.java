import java.util.*;

public class p120811 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120811
    // 중앙값 구하기
    // ----------------------------------------------------------------------

    public int solution(int[] array) {
        Arrays.sort(array);
        return array[array.length / 2];
    }
}