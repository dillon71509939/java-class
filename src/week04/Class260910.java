package week04;
import java.util.Scanner;
public class Class260910 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);       //이거 매우중요 이거없으면 스캐너 안됨
//        int score = 60;       //pdf 9
//        if (score >= 60) {
//            System.out.println("합격");
//        }
//        System.out.println("확인 완료");


//        int amount = 29999;       // pdf 10
//        int deliveryfee;
//
//        if (amount >= 30000)
//        {
//            System.out.printf("배송비는 0 원입니다");
//        }
//        else
//        {
//            System.out.println("산지를 제외한 배송비는 3000원 입니다");
//        }
//
//        System.out.printf(deliveryfee);


//        int amount = 60_000;        //pdf 11   @@if 속 조건식 맞는지 확인필요.
//        boolean member = true;
//        int rate;
//        if ( amount == 60000 && member == true)
//        {
//            rate = 10;
//        } else if (amount == 20000 && member == true)
//        {
//            rate = 5;
//        } else
//        {
//            rate = 0;
//        }


//        int score = 75;     //pdf 13        @@이거 grade를 사용하여 표현하도록 따로 ㄱ
//        String grade;
//
//        if( score >= 90)
//        {
//            System.out.println("A 입니다");
//        }
//        else if( score <= 90 && score >= 80)
//        {
//            System.out.println("B 입니다");
//        }
//        else if( score <= 80 && score >= 70)
//        {
//            System.out.println("C 입니다");
//        }
//        else
//        {
//            System.out.println("D 입니다");
//        }


//        int number      //pdf 20
//                = (int) (Math.random() * 6) + 1;
//        System.out.println(number);
//
//        if(number == 1){
//            System.out.println("1번");
//        }
//        else if(number == 2){
//            System.out.println("2번");
//        }
//        else {
//            System.out.println("3번부터 6번");
//        }


//        int menu = 2;       //pdf 23
//
//        switch (menu){
//            case 1:
//                System.out.println("결제 문의");
//                break;
//            case 2:
//                System.out.printf("배송문의");
//                break;
//            default:
//                System.out.println("기타 문의");
//        }


//        int time = 9;       //pdf 24
//        switch (time) {
//            case 8:
//                System.out.println("출근");
//            case 9:
//                System.out.println("회의");
//            case 10:
//                System.out.println("업무");
//            default:
//                System.out.println("외근");
//        }


//        char grade = 'B';       //pdf 30
//
//        switch (grade){
//            case 'A', 'a' -> System.out.println("우수 회원");
//            case 'B', 'b' -> System.out.println("일반 회원");
//            default -> System.out.println("손님");
//        }


//        String status = "PAYMENT";      // 이건 pdf에 없던 코드. 직접 생각해서 작성해본 실습코드. (교수님 추천: 스캐너)
//
//        String message = switch (status) {      //pdf 31
//            case "PAYMENT" -> "결제 확인 중";
//            case "PREPARING" -> "상품 포장 중";
//            case "SHIPPING" -> "배송 중";
//            case "COMPLETED" -> "배송 완료";
//            default -> "알 수 없는 상태";
//        };
//        System.out.println(message);


//        for (int i = 1; i <= 10; i++){        //pdf 36
//            System.out.println(i + " ");
//        }


//        for(int row = 1; row <= 3; row++){      //pdf 42
//            for(int column = 1; column <= 5; column++){
//                int seat = (row -1) * 5 + column;
//                System.out.println(seat + " ");
//            }
//            System.out.println();
//        }


//        for (float x = 0.1f;        //pdf 43
//             x <= 1.0f; x += 0.1f) {
//            System.out.println(x);
//        }
//        // 중간부터 근삿값이 보일 수 있다.


//        boolean running = true;     //pdf 49 이건 안써도되는데 직접써보면서 공부 ㄱ
//        int speed = 0;
//
//        while(running){
//            int menu = scanner.nextInt();
//
//            if(menu == 1) speed++;
//            else if (menu ==)
//        }


//        int total = 0;      //pdf holy Scanner 선언 왜 안되는거지
//        int value = scanner.nextInt();
//        while (value != -1) {
//            total += value;
//            value = scanner.nextInt();
//        }
//        System.out.println(total);

//        String savePin = "2580";        //pdf 57
//        String inputPin;
//        int attempt = 0;
//
//        do{
//            inputPin = scanner.nextLine();
//            attempt++;
//        }
//        while(! inputPin.equals(savePin) && attempt <3);
//        if (inputPin.equals(savedPin)) {
//            System.out.println("로그인 성공");
//        }


//        int completCount = 0;       //pdf 65 마저 완성 ㄱ
//        int cancellCount = 0;
//        int salesTotal = 0;
//
//        for(int order = 1; order <= 5; order++){
//            System.out.println(order + "번 주문 금액을 입력하세요. 취소 주문은 -1: ");
//            int amount = scanner.nextInt();
//        }
//
//        if(amount == -1){
//            cancellCount++;
//            System.out.println("취소 주문은 매출 계산에서 제외합니다.");
//            continue;
//        }
    }
}
