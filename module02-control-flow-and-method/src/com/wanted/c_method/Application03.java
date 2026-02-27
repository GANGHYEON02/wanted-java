package com.wanted.c_method;

public class Application03 {

    public static void main(String[] args) {

        /* im.
        *   전달 인자(arguments)와 매개변수(parameter) 를 이용한 메서드 호출
        *   -변수의 종류
        *   1. 지역변수
        *   2. 매개변수
        *   3. 전역변수
        *   4. 클래스(static)변수
        * -----
        *   지역변수는 선언한 메서드 블럭 내부에서만 사용이 가능하다.
        *   이것을 지역변수의 scope라고한다.
        *   따라서 왜?
        *   다른 메서드들 간에 값의 공유가 필요할때, 메서드 호출시 사용하는 괄호()를 이용하여 값을 전달할 수 있다.
        *   이 때 전달하는 값을 전달인자라고 부르고
        *   메서드 선언부 괗호 안에 전달 인자를 전달받기 위해 선언하는 변수를 매개변수 라고 한다.
        * */

        //호출하기 위한 사전 준비
        Application03 app3 = new Application03();

        app3.testMethod(40);
        byte byteage= 10; // 암묵적 형변환
        app3.testMethod(byteage);
        long longage = 20000;
        app3.testMethod((int) longage); //명시적 형 변환

    }

    public void testMethod(int age){
        System.out.println("당신의 나이는 " + age + "세 입니다.");
    }

}
