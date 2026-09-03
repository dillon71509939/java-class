package week03;

public class Class260903 {
    public static void main(String[] args){

//        int temparature = 12;     //연산자 부호 붙이기 pdf.6
//        int belowZero = -temparature;
//
//        System.out.println(temparature);
//        System.out.println(belowZero);
//        System.out.println(-belowZero);


//        int count = 3;      //증감연산자 전위 후위 차이 pdf.8
//
//        int a = ++count;        //이거 한번 풀어서 시도해보자. + 1 하고 대입하냐 or 변수 대입후 + 1 하냐 차이인듯.
//        int b = count++;
//
//        System.out.println(a);
//        System.out.println(b);
//        System.out.println(count);
//
//        int count = 3;
//        for(int i = 0; i < count; i++){
//            "실행"
//        }
//
//        int count = 3;
//
//        while (count < 3){
//            "조건"
//
//            count++;
//        }

//        int total = 5;      // pdf 13
//        int people = 2;
//
//        int a = total / people;
//        double b = total / people;
//        double c = (double) total / people;
//
//        System.out.println(c);

//        int total = 5;        // pdf 14
//        int people = 2;
//
//        double late
//                = (double) (total / people);
//        double early
//                = (double) total / people;
//
//        System.out.println(late);
//        System.out.println(early);

//        int number = -7;        // pdf 15
//
//        System.out.println(number / 3);
//        System.out.println(number % 3);
//
//        boolean even = number % 2 == 0;
//        boolean odd = number % 2 != 0;
//
//        System.out.println(even);
//        System.out.println(odd);


//        byte x = 10;        //pdf 17
//        byte y = 20;
//        int result = x + y;
//        byte wrong = x + y;  // 빨간밑줄 나옴, byte byte = int 이기때문.
//        byte narrowed = (byte) (x + y);
//        System.out.println(result);
//        System.out.println(narrowed);


//        int a = 7;      //pdf 18
//        int b = 3;
//
//        int x = a + b;
//        int y = a - b;
//        int z = a * b;
//        int j = a / b;
//        int k = a % b;
//
//        System.out.println(x);
//        System.out.println(y);
//        System.out.println(z);
//        System.out.println(j);
//        System.out.println(k);


//        int max = Integer.MAX_VALUE;        // pdf 22 , 23
//        int overflow = max + 1;
//        System.out.println(max);
//        System.out.println(overflow);
//
//        int min = Integer.MIN_VALUE;
//        int underflow = min - 1;
//        System.out.println(min);
//        System.out.println(underflow);


//        double sum = 0.0;       // pdf 30   정확한계산일땐 정수를 쓰자
//        sum += 0.1;
//        sum += 0.1;
//        sum += 0.1;
//        sum += 0.1;
//        sum += 0.1;
//        sum += 0.1;
//        sum += 0.1;
//        sum += 0.1;
//        sum += 0.1;
//        sum += 0.1;
//        System.out.println(sum);


//        long priceWon = 3_500;      // pdf 31
//        long count = 4;
//        long discountRate = 10;
//
//        long subtotalWon = priceWon * count;
//        long discountWon
//                = subtotalWon * discountRate / 100;
//        long paymentWon
//                = subtotalWon - discountWon;
//
//        System.out.println(paymentWon);


//        double normal = 10.0 / 2.0;     //pdf 38
//        double infinity = 10.0 / 0.0;
//        double nan = 0.0 / 0.0;
//        System.out.println(normal); // 5.0
//        System.out.println(infinity); // Infinity
//        System.out.println(nan); // NaN


//        double result = 10.0 / 0.0;     //pdf 39
//        boolean infinite
//                = Double.isInfinite(result);
//        boolean nan
//                = Double.isNaN(result);
//        boolean invalid = infinite || nan;
//        System.out.println(infinite); // true
//        System.out.println(nan); // false
//        System.out.println(invalid); // true


//        String a = "Java";      // pdf 46, equals 와 == 는 String 에서 객체 or 문자열자체를 보냐의 차이임.
//        String b = "Java";
//        String c = new String("Java");
//        System.out.println(a == b); // true 가능
//        System.out.println(a == c); // false
//        System.out.println(a.equals(c)); // true


//        int age = 27;       //pdf 53
//
//        boolean atLeast19 = age >= 19;
//        boolean atMost34 = age <=34;        // 1. false가 나오게하려면 연산자를 >= 로 바꿔봐  3. 범위를 25로 좁혀봐,밑비교는 &&로.
//        boolean inRange = atLeast19 && atMost34;        // 2. 비교 연산자를 || 로 바꿔서 실행해보자.
//
//        System.out.println(inRange); // true


//        int divisor = 0;
//        boolean safe = divisor != 0 && 10 / divisor > 1;
//
//        System.out.println(safe); // false
//// 나눗셈은 실행되지 않는다


//        int first = 7; // ...0111       //pdf 61
//        int second = 8; // ...1000
//        int firstLastBit = first & 1;
//        int secondLastBit = second & 1;
//        System.out.println(firstLastBit); // 1
//        System.out.println(secondLastBit); // 0


//        int value = 3;      //pdf 66 비트이동 연산자, 언제사용할까 생각해보자.
//        int one = value << 1;
//        int two = value << 2;
//        System.out.println(one); // 6
//        System.out.println(two); // 12
//        System.out.println(value >> 1); // 1
//        System.out.println(value >>> 1); // 1


//        int total = 0;      //pdf 70
//        total += 3500; // total = total + 3500;
//        total += 2000; // total = total + 2000;
//        total -= 500; // total = total - 500;
//        System.out.println(total);


//        int score = 65;     //pdf 74
//        String result = score >= 60 ? "합격" : "재시험";
//        System.out.println(result); // 합격


//        int price = 3_000;      //pdf 79
//        int delivery = 500;
//        int count = 2;
//        int first = price + delivery * count;
//        int second = (price + delivery) * count;
//        System.out.println(first); // 4000
//        System.out.println(second); // 7000

    }
}
