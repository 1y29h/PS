public class p012912 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/12912
    // 두 정수 사이의 합
    // ----------------------------------------------------------------------

    public long solution(int a, int b) {
        return ((long) a + b) * (Math.abs(a - b) + 1) / 2;
    }
}