public class p012903 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/12903
    // 가운데 글자 가져오기
    // ----------------------------------------------------------------------

    public String solution(String s) {
        int len = s.length();
        return s.substring((len - 1) / 2, len / 2 + 1);
    }
}