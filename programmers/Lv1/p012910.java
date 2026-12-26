import java.util.*;

public class p012910 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/12910
    // 나누어 떨어지는 숫자 배열
    // ----------------------------------------------------------------------

    public int[] solution(int[] arr, int divisor) {
        int index = 0;

        for (int num : arr) {
            if (num % divisor == 0) {
                arr[index++] = num;
            }
        }

        if (index == 0) return new int[]{-1};

        arr = Arrays.copyOf(arr, index);
        Arrays.sort(arr);
        return arr;
    }
}