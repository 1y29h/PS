public class p120844 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120844
    // 배열 회전시키기
    // ----------------------------------------------------------------------

    public int[] solution(int[] numbers, String direction) {
        int[] answer = new int[numbers.length];

        for (int i = 0; i < numbers.length; i++) {
            if (direction.equals("left")) answer[i] = numbers[(i + 1) % numbers.length];
            else answer[i] = numbers[(numbers.length - 1 + i) % numbers.length];
        }

        return answer;
    }
}