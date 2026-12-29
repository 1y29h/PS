public class p120864 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120864
    // 숨어있는 숫자의 덧셈 (2)
    // ----------------------------------------------------------------------

    public int solution(String my_string) {
        int answer = 0;
        int num = 0;

        for (char c : my_string.toCharArray()) {
            if ('0' <= c && c <= '9') num = num * 10 + (c - '0');
            else {
                answer += num;
                num = 0;
            }
        }

        return answer + num;
    }
}