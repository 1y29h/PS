public class p012899 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/12899
    // 124 나라의 숫자
    // ----------------------------------------------------------------------

    public String solution(int n) {
        StringBuilder sb = new StringBuilder();

        while (n > 0) {
            int remainder = n % 3;

            if (remainder == 0) {
                sb.append('4');
                n = n / 3 - 1;
            } else {
                sb.append((char) ('0' + remainder));
                n /= 3;
            }
        }

        return sb.reverse().toString();
    }
}