package week04;

import java.util.Scanner;

/*
 * [최종 실습 1] 원하는 범위의 구구단 출력하기
 *
 * 해야 할 일
 * 1. 시작 단과 끝 단은 2~9만 허용한다.
 * 2. 시작 단이 끝 단보다 크면 계산하지 않고 안내 문구를 출력한다.
 * 3. 바깥쪽 for문은 단을 바꾸고, 안쪽 for문은 1~9를 곱한다.
 * 4. 한 단을 모두 출력한 뒤에는 빈 줄을 한 줄 출력한다.
 *
 * 실행 예
 * 시작 단(2~9): 2
 * 끝 단(2~9): 3
 * [2단]
 * 2 x 1 = 2
 * ...
 * 2 x 9 = 18
 *
 * [3단]
 * 3 x 1 = 3
 * ...
 * 3 x 9 = 27
 *
 * 주의
 * 현재 파일은 컴파일되지만 TODO에 들어 있는 조건식과 0은 임시값이다.
 * TODO 1부터 순서대로 바꿔야 정상적으로 동작한다.
 */
public class FinalMultiplicationTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("===== 원하는 범위의 구구단 =====");
        System.out.print("시작 단(2~9): ");
        int startDan = scanner.nextInt();
        System.out.print("끝 단(2~9): ");
        int endDan = scanner.nextInt();

        // TODO 1: 위의 입력 규칙을 만족하지 않는 경우를 하나의 조건식으로 작성한다.
        boolean invalid = (startDan > endDan) || (startDan < 2) || (endDan >9);        //교수님이 지도해주신 사항, 나도 아예 놓친부분. 시작단이 2~9여야하는 조건을 만족하지 못하고 1을 입력해도 1단부터 시작해버림. 기존코드 invalied = startDan > endDan
        //이거 추가오류. (startDan > endDan) || (startDan < 2) 이렇게 수정했는데 잘되는가 싶더니 끝단이 9넘어가도 작동이 되버리는 참사가,,,,  수정뒤 작동은하는데 교수님 참조코드와 많이 다름. 비교하여 무슨 차이인지 추가공부바람.

        if (invalid) {
            System.out.println("2~9 범위를 순서대로 입력하세요.");      //이러고 시스템종료가아니라 여기서 35행으로 올라가는 반복 or 조건문을 활용하면 좋을듯. while로?
        } else {
            // TODO 2: 바깥쪽 for문의 초기식, 조건식, 증감식을 모두 작성한다.
            for (int dan = startDan; dan <= endDan; dan += 1) {     //디버깅전 dan < endDan 이라하여 끝단보다 1단적게 출력됨. <= 으로 수정함. 추가공부바람
                System.out.println("[" + dan + "단]");

                // TODO 3: 안쪽 for문의 초기식, 조건식, 증감식을 모두 작성한다.
                for (int number = 1; number <= 9; number += 1) {     //디버깅전 number < 9 라하여 곱의 뒷값이 8까지밖에 출력안됨. <=으로 수정함. 추가공부바람
                                                                     //디버깅전 뒷곱 0부터 곱함, int number = 0; 을 int number 1; 수정.
                    // TODO 4: 한 줄에 출력할 구구단 계산 결과를 구한다.
                    int result = dan * number;
                    System.out.println(dan + " x " + number + " = " + result);
                }

                System.out.println();
            }
        }

        scanner.close();
    }
}
