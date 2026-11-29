public class p120908 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120908
    // 문자열안에 문자열
    // ----------------------------------------------------------------------

    public int solution(String str1, String str2) {
        if (str1.contains(str2)) return 1;
        return 2;
    }
}