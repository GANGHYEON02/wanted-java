package com.wanted.c_method;

public class Application04 {

    public static void main(String[] args) {

        /*im.
        *   다른 클래스에 존재하는 메서드 호출하기
        * */

        //스캐너 객체로 변경해서 계산기 만드는 실습해보기
        int first = 100;
        int second = 50;

        calculator calc = new calculator();

        int min = calc.minNumberOf(first, second);

        System.out.println("두 수 중 최솟값은 : " +  min + "입니다.");

        /* im.
         *   static으로 선언한 메서드 호출 방법 맛보기
         *   다른 클래스에 작성한 static 메서드의 경우 호출 시
         *   클래스명을 반드시 기술해야 한다.
         *   -사용방법 : 클래스명.메서드명();
         * */

        int max = calculator.maxNumberOf(first, second);
        System.out.println("두 수 중 최솟값은 : " +  max + "입니다.");

    }

}
