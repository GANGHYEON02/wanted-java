package com.wanted.c_method;

public class Application02 {
    /*메서드란?
    * 메서드는 어떤 특정 작업을 수행하기 위한 명령문의 집합이다.
    * */

    public static void main(String[] args) {

        //1.메인 메서드가 가장 먼저 동작함
        System.out.println("main() 시작됨");

        //2. 메인 메서드 바깥에 methodA를 하나 추가해보자.

        //5. 작성한 메서드 methodA 를 호출하는 구문
        //클래스명, 변수명 = new 클래스명();
        Application02 app2 = new Application02();
        app2.methodA(); //메서드 호출 구문

        System.out.println("프로그램 종료됨");
        //6.최 하단부 종료 코드

        //7. methodA흐름 확인 후 methodB() 추가
    }

    //메인 메서드에서 호출이 되는지 확인
    public void methodA(){
        //호출 확인을 위한 출력 구문
        System.out.println("methodA호출됨");

        //12. methodB호출 구문 작성
        methodB();

        //13. methodA() 종료되는 시점 확인을 위한 출력문 작성
        System.out.println("methodA종료됨");

    }

    //호출 확인을 위한 methodB작성
    public void methodB(){

        //methodA와 같은 방식으로 호출 확인을 위한 출력 구문
        System.out.println("methodB호출됨");

        //10. 작성만 해두고 APP을 동작시켜본다.
        //실행을 하면 methodB의 출력 구문은 동작하지 않는다. 왜냐면 부르지 않았기 때문이다.

        //11. methodA()  내부에서 methodB를 호출 해보겠다.
    }
}
