package com.wonted.b_variable.chap01;

public class Application {

    public static void main(String[] args) {


        /*
        * 리터럴 이란?
        * -리터럴은 소스 코드에 직접 작성된 "값" 그 자체를 의미한다.
        * -리터럴은 변수에 저장되기 전 순수한 값을 의미한다.
        * */

        //int -> 자료형
        //ex -> 변수
        //10 -> 리터럴

        //숫자형(정수형)
        byte bNum = 10;
        short sNum = 10;
        int ex = 10;
        long l = 10;

        //추후에 확인
//        String str = "문자열";

        //문자형
        char ch = '문';

        //논리형
        boolean bl = false;
        boolean bl1 = true;

        //실수형
        float fl = 3.14f;
        double dl = 3.45;

        //-------------------------------------
        //변수의 선언과 초기화
        //변수의 선언
        int number3;

        //변수의 초기화
        number3 = 30;

        int number = 10;
        int number2 = 20;

        System.out.println(number);
        System.out.println("첫 번쨰 숫자는: "+ number + "입니다.");



    }

}
