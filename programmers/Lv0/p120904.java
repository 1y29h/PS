public class p120904 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120904
    // 숫자 찾기
    // ----------------------------------------------------------------------

    public int solution(int num, int k) {
        String temp = Integer.toString(num);

        for (int i = 0; i < temp.length(); i++) {
            if (temp.charAt(i) - '0' == k) return i + 1;
        }

        return -1;
    }
}