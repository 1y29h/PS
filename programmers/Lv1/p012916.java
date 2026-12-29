public class p012916 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/12916
    // 문자열 내 p와 y의 개수
    // ----------------------------------------------------------------------

    boolean solution(String s) {
        int count = 0;

        for (char c : s.toCharArray()) {
            if (c == 'p' || c == 'P') count++;
            else if (c == 'y' || c == 'Y') count--;
        }

        return count == 0;
    }
}