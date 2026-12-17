public class p120895 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120895
    // 인덱스 바꾸기
    // ----------------------------------------------------------------------

    public String solution(String my_string, int num1, int num2) {
        char[] arr = my_string.toCharArray();

        char temp = arr[num1];
        arr[num1] = arr[num2];
        arr[num2] = temp;

        return new String(arr);
    }
}