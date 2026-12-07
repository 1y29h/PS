public class p120839 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120839
    // 가위 바위 보
    // ----------------------------------------------------------------------

    public String solution(String rsp) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < rsp.length(); i++) {
            char c = rsp.charAt(i);

            if (c == '2') sb.append('0');
            else if (c == '0') sb.append('5');
            else sb.append('2');
        }

        return sb.toString();
    }
}
