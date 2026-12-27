public class p120838 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120838
    // 모스부호 (1)
    // ----------------------------------------------------------------------

    public String solution(String letter) {
        String[] morseCodes = {".-", "-...", "-.-.", "-..", ".", "..-.", "--.", "....", "..", ".---", "-.-", ".-..", "--", "-.", "---", ".--.", "--.-", ".-.", "...", "-", "..-", "...-", ".--", "-..-", "-.--", "--.."};
        StringBuilder sb = new StringBuilder();

        for (String code : letter.split(" ")) {
            for (int i = 0; i < morseCodes.length; i++) {
                if (code.equals(morseCodes[i])) {
                    sb.append((char) ('a' + i));
                    break;
                }
            }
        }

        return sb.toString();
    }
}