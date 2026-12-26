public class p012911 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/12911
    // 다음 큰 숫자
    // ----------------------------------------------------------------------

    public int solution(int n) {
        int count = Integer.bitCount(n);

        while (true) {
            n++;
            if (Integer.bitCount(n) == count) return n;
        }
    }
}