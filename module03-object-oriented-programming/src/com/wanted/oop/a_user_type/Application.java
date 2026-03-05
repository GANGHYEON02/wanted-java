package com.wanted.oop.a_user_type;

public class Application {
    public static void main(String[] args) {

        /*im.
        *  지금까지 우리는 java에서 공부하는 자료를 취급하는 자료형에 대해서 알아보았다.
        *    - 회원 정보를 관리하는 시뮬레이션 실행
        *   -회원 : 아이디, 패스워드, 이름, 나이, 성별, 취미
        *   */

        String id = "user01";
        String psw = "pass01";
        String name = "조평훈";
        int age = 20;
        char gender = '남';
        String[] hobby = {"탁구", "배드민턴","야구 시청"};

        /*위에 작성한 1명의 회원 정보 출력하기*/
        System.out.println("id = " + id);
        System.out.println("psw = " + psw);
        System.out.println("name = " + name);
        System.out.println("age = " + age);
        System.out.println("gender = " + gender);
        for(int i = 0; i < hobby.length; i++){
            System.out.print(hobby[i] + " ");
        }
        //개행을 위한 구문
        System.out.println();

        /*im.
        *  위 처럼, 이렇게 각각의 변수로 관리를 하게 되면 여러 단점이 존재한다.
        *   1. 변수명을 다 관리해야 하는 어려움이 생긴다.
        *   2. 모든 회원 정보를 인자로 메소드를 호출 시 값을 전달해야 한다면 너무 많은 값들을 인자로 전달해야 하기
        *   때문에 한 눈에 안 들어온다.
        *   3. 리턴 구문은 항상 1개의 값만 가능하기 떄문에 회원 정보를 묶어서 return할 수 없다.
        *
        *   -------------------------------------------------------
        *   위 단점들을 극복하기 위해 사용자 정의의 자료형이 나왔다.*/

        /*im.
        *  사용자 정의의 자료형 사용해보기
        *   1. 클래스명, 뱐수명 = new 클래스명();
        *   지금까찌 이렇게 작성한 구문은 객체를 생성하는 구문이다.
        *   2. 사용자 정의의 자료형인 클래스를 생성하면, 클래스에 우리가 정의한 필드(전역변수), 메서드
        *   대로 객체가 생성된다.
        *   */

        Member member = new Member();
        /*멤버가 가진 값에 접근하기 위해서는 인스턴스 변수명.필드명
        *   여기서 . 은 참조연산자로써 레퍼런스 변수가 참조하고 있는 주소에 접근하겠다는 의미이다.*/

        System.out.println("member 가 가진 이름 : " + member.name);
        System.out.println("member 가 가진 나이 : " + member.age);

        //필드에 접근해서 값을 초기화
        member.id = "user02";
        member.pwd = "pass02";

        System.out.println("member 가 가진 아이디 : " + member.id);
        System.out.println("member 가 가진 비밀번호 : " + member.pwd);


    }

}
