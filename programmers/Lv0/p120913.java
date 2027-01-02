public class p120913 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120913
    // 잘라서 배열로 저장하기
    // ----------------------------------------------------------------------

    public String[] solution(String my_str, int n) {
        int len = my_str.length();
        String[] answer = new String[(len + n - 1) / n];

        for (int i = 0; i < answer.length; i++) {
            answer[i] = my_str.substring(n * i, Math.min(n * (i + 1), len));
        }

        return answer;
    }
}