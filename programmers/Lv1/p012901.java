public class p012901 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/12901
    // 2016년
    // ----------------------------------------------------------------------

    public String solution(int a, int b) {
        String[] days = {"SUN", "MON", "TUE", "WED", "THU", "FRI", "SAT"};
        int[] months = {31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        int index = 5;

        for (int month = 0; month < a - 1; month++) {
            index = (index + months[month]) % 7;
        }

        index = (index + b - 1) % 7;
        return days[index];
    }
}