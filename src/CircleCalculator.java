public class CircleCalculator {

    // 원의 넓이를 계산하는 함수
    public double circleArea(double r) {
        if (r < 0) {
            System.out.println("반지름은 음수가 될 수 없습니다");
            return 0;
        }

        double result;
        result = 3.14 * r * r; // 원의 넓이 = π * r²
        return result;
    }
}
