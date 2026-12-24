public class p120886 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120886
    // A로 B 만들기
    // ----------------------------------------------------------------------

    public int solution(String before, String after) {
        int[] counts = new int[26];

        for (int i = 0; i < before.length(); i++) {
            counts[before.charAt(i) - 'a']++;
            counts[after.charAt(i) - 'a']--;
        }

        for (int count : counts) {
            if (count != 0) return 0;
        }

        return 1;
    }
}