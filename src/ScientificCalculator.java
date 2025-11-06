// 팩토리얼 기능을 추가한 계산기
public class ScientificCalculator extends AdvancedCalculator {

    // 팩토리얼을 계산
    public long factorial(int n) {

        // 음수일 경우 계산 불가
        if (n < 0) {
            System.out.println("음수는 팩토리얼을 계산할 수 없습니다.");
            return 0;
        }

        // 결과를 저장할 변수
        long result = 1;

        // 1부터 n까지 곱하기
        for (int i = 1; i <= n; i++) {
            result = result * i;
        }

        // 계산 결과 반환
        return result;
    }

    // 결과를 출력
    public void displayFactorial(int n) {
        long result = factorial(n);
        System.out.println(n + "! = " + result);
    }
}
