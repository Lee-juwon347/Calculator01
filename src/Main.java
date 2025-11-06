// 계산기  메인 클래스
public class Main {
    public static void main(String[] args) {

        // 기본 계산기
        Calculator basicCalc = new Calculator();

        // 임의 숫자
        basicCalc.setNumbers(10, 5);

        // 덧셈
        basicCalc.add();
        basicCalc.displayResult("+");

        // 뺄셈
        basicCalc.subtract();
        basicCalc.displayResult("-");

        // 고급 계산기 만들기
        AdvancedCalculator advCalc = new AdvancedCalculator();

        // 곱셈
        advCalc.setNumbers(3, 4);
        advCalc.multiply();
        advCalc.displayResult("*");

        // 나눗셈
        advCalc.setNumbers(8, 2);
        advCalc.divide();
        advCalc.displayResult("/");



        // 과학 계산기 (팩토리얼)
        ScientificCalculator sciCalc = new ScientificCalculator();
        int n = 5; // 계산할 숫자
        sciCalc.displayFactorial(n);


        // 원의 넓이 계산기
        CircleCalculator circleCalc = new CircleCalculator();
        double r = 10; // 반지름
        double area = circleCalc.circleArea(r);
        System.out.println("반지름 " + r + "의 원 넓이 = " + area);
    }
}