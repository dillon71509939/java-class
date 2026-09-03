package week03;

import java.util.Scanner;

public class OperatorTableCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("첫 번째 수: ");
        double first = scanner.nextDouble();

        System.out.print("두 번째 수: ");
        double second = scanner.nextDouble();

        boolean canDivide = second != 0.0; // 두번째 수 0인지 아닌지 bool 값으로 추출후 canDvide 변수에 저장, 나눗,나머지 분기로 활용, 여기서다막힘, 0.0은 더블
        // canDivide 에서 추가적으로 safe 변수라던지 분기장치 만들어야되나 싶어서 고민 엄청함.

        double sum = first + second;
        double difference = first - second;
        double product = first * second;
        String quotientText = canDivide ? String.valueOf(first / second) : "0 불가"; //지난시간 내용 복습 필요
        String remainderText = canDivide ? String.valueOf(first % second) : "0 불가"; //지난시간 내용 복습 필요



        boolean sameValues = first == second;
        boolean firstIsGreater = first > second;
        System.out.println("덧셈: " + sum);
        System.out.println("뺄셈: " + difference);
        System.out.println("곱셈: " + product);
        System.out.println("나눗셈: " + quotientText);
        System.out.println("나머지: " + remainderText);
        System.out.println("두 값이 같은가: " + sameValues);
        System.out.println("첫 값이 더 큰가: " + firstIsGreater);
        scanner.close();
    }
}

//과제제출 커밋용 주석