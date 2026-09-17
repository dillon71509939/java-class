package week05;
import java.util.Arrays; //260917에 import 한것
import java.util.Scanner;

public class Class260917 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

//        int[] scores = {70, 80};      //pdf5
//        int[] copied = scores;
//        copied[0] = 100;
//
//        System.out.println(scores[0]);


//        int[] original = {80, 90, 100};       //pdf 8
//        int[] alias = original;
//        alias[1] = 50;
//
//        System.out.println(original[1]);
//        System.out.println(original == alias);
//        // 출력: 50
//        // 출력: true


//        int[] numbers1 = {10, 20, 30};      //pdf10
//        int[] numbers2 = {10, 20, 30};
//        int[] numbers3 = numbers1;
//
//        System.out.println(numbers1 == numbers2);
//        System.out.println(numbers1 == numbers3);
//        System.out.println(Arrays.equals(numbers1, numbers2));


//        String[] names = new String[3];     //pdf 12
//        System.out.println(names.length);
//        System.out.println(names[0]);
//        // 출력: 3
//        // 출력: null
//        // names[0].length();
//        // NPE 발생


//        String order = "COFFEE,2,HOT";      //pdf 14
//        String[] parts = order.split(",");
//        if (parts.length == 3) {
//            System.out.println("상품: " + parts[0]);
//            System.out.println("수량: " + parts[1]);
//            System.out.println("옵션: " + parts[2]);


//        int[] scores;     //pdf 17
//        scores = new int[5];
//        scores[0] = 95;
//        scores[1] = 88;
//        System.out.println(scores[0]);      //3 인덱스 지정시 출력값 0

//        String[] scores;        //pdf 17 교수님의 String 변조버전
//        scores = new String[5];
//        scores[0] = "95";
//        scores[1] = "88";
//        System.out.println(scores[3]);


//        int[] scores = {95, 88, 72, 64, 100};       //pdf 18
//        int[] backup;
//        backup = new int[] {95, 88, 72};
//        // backup = {95, 88, 72};
//        // 위 문장은 컴파일 오류


//        int[] numbers = {10, 20, 30};     //pdf 19
//        System.out.println(numbers[0]);
//        System.out.println(numbers[2]);
//        //System.out.println(numbers[3]);     //에러이유: 범위 밖임.
//        // ArrayIndexOutOfBoundsException


//        int[] scores = new int[5];        //pdf 20,21
//        for (int index = 0; index < scores.length; index++) {
//            System.out.print((index + 1) + "번 점수: ");
//            scores[index] = scanner.nextInt();
//        }
//
//        int total = 0;
//        for (int index = 0; index < scores.length; index++) {
//            total += scores[index];
//        }
//        double average = (double) total / scores.length;


//        int[][] dailySales = {          //pdf26~27
//                {12000, 18000, 9000},
//                {21000, 15000},
//                {8000, 11000, 17000, 13000}
//        };
//        System.out.println(dailySales[1].length);
//        // 출력: 2
//
//
//        for (int row = 0; row < dailySales.length; row++) {
//            for (int column = 0; column < dailySales[row].length; column++) {
//                System.out.println(dailySales[row][column]);
//            }
//        }
//
//
//        int grandTotal = 0;     //pdf 28---------------------------------------이거 왜 안나올지 스스로 찾아보기.
//        for (int day = 0; day < sales.length; day++) {
//            int dayTotal = 0;
//            for (int amount : sales[day]) {
//                dayTotal += amount;
//            }
//            grandTotal += dayTotal;
//        }


//        int[] original = {10, 20, 30};
//        int[] longer = Arrays.copyOf(original, 5);
//        int[] shorter = Arrays.copyOf(original, 2);
//          // longer: [10, 20, 30, 0, 0]
//          // shorter: [10, 20]
    }
}