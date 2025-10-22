// TIP: 코드를 실행하려면 Shift + F10을 누르거나, 왼쪽 초록 ▶ 버튼을 클릭하세요.
public class Main {
    public static void main(String[] args) {

        // Calculator
        Calculator basicCalc = new Calculator();
        basicCalc.setNumbers(10, 5);
        basicCalc.add();
        basicCalc.displayResult("+");
        basicCalc.subtract();
        basicCalc.displayResult("-");

        // AdvancedCalculator
        AdvancedCalculator advancedCalc = new AdvancedCalculator();
        advancedCalc.setNumbers(20, 7);
        advancedCalc.multiply();
        advancedCalc.displayResult("*");

        advancedCalc.setNumbers(9, 3);
        advancedCalc.divide();
        advancedCalc.displayResult("/");

        // ScientificCalculator(팩토리얼 기능 추가)
        ScientificCalculator sciCalc = new ScientificCalculator();

        // 팩토리얼 예시 1: 5! = 120
        sciCalc.setNumbers(5, 0);
        sciCalc.factorial();
        sciCalc.displayFactorial();

        // 팩토리얼 예시 2: 0! = 1
        sciCalc.setNumbers(0, 0);
        sciCalc.factorial();
        sciCalc.displayFactorial();

        // 팩토리얼 예시 3: 음수 입력 시 예외 처리
        sciCalc.setNumbers(-3, 0);
        sciCalc.factorial();
        sciCalc.displayFactorial();
    }
}
