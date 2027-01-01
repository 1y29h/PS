import java.util.*;

public class p120853 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120853
    // 컨트롤 제트
    // ----------------------------------------------------------------------

    public int solution(String s) {
        StringTokenizer st = new StringTokenizer(s);
        int result = 0;
        int last = 0;

        while (st.hasMoreTokens()) {
            String str = st.nextToken();

            if (str.equals("Z")) result -= last;
            else {
                last = Integer.parseInt(str);
                result += last;
            }
        }

        return result;
    }
}