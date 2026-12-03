public class p120818 {

    // ----------------------------------------------------------------------
    // https://school.programmers.co.kr/learn/courses/30/lessons/120818
    // 옷가게 할인 받기
    // ----------------------------------------------------------------------

    public int solution(int price) {
        if (price >= 500000) return price * 80 / 100;
        if (price >= 300000) return price * 90 / 100;
        if (price >= 100000) return price * 95 / 100;
        return price;
    }
}