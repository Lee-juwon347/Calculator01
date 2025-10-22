public class ScientificCalculator extends AdvancedCalculator {

    // n! 계산 메서드
    public int factorial() {
        int n = num1; // 입력값 보존

        if (n < 0) {
            System.out.println("음수는 팩토리얼을 계산할 수 없습니다.");
            result = Integer.MAX_VALUE; // 에러 표준 처리
            return result;
        }

        if (n == 0 || n == 1) {
            result = 1;
            num1 = n;
            return result;
        }

        int acc = 1;
        for (int i = 2; i <= n; i++) {
            setNumbers(acc, i);  // 부모 클래스의 메서드 사용
            acc = multiply();    // AdvancedCalculator의 multiply() 호출
        }

        num1 = n; // 원래 입력 복원
        result = acc;
        return result;
    }

    public void displayFactorial() {
        System.out.println(num1 + "! = " + result);
    }
}