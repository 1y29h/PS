public class p012918 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/12918
    // 문자열 다루기 기본
    // ----------------------------------------------------------------------

    public boolean solution(String s) {
        if (s.length() != 4 && s.length() != 6) return false;

        for (char c : s.toCharArray()) {
            if (c < '0' || '9' < c) return false;
        }

        return true;
    }
}