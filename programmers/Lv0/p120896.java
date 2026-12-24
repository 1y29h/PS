public class p120896 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120896
    // 한 번만 등장한 문자
    // ----------------------------------------------------------------------

    public String solution(String s) {
        StringBuilder sb = new StringBuilder();
        int[] counts = new int[26];

        for (char c : s.toCharArray()) {
            counts[c - 'a']++;
        }

        for (int i = 0; i < counts.length; i++) {
            if (counts[i] == 1) sb.append((char) ('a' + i));
        }

        return sb.toString();
    }
}