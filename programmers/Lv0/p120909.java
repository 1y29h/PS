public class p120909 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120909
    // 제곱수 판별하기
    // ----------------------------------------------------------------------

    public int solution(int n) {
        int root = (int) Math.sqrt(n);
        return root * root == n ? 1 : 2;
    }
}