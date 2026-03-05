package com.wanted.oop.d_constructor.use;

import java.time.LocalDateTime;

public class Application {
    public static void main(String[] args) {

        /*im.
        *  생성자를 이용한 초기화와, 설정자를 이용한 초기화
        *   1 .생성자를 이용한 초기화
        *   -장점 ㅣ setter메서드 여러번 호출해서 사용하지 않고 한 번의
        *   호출로 객체 생성 및 초기화를 진행할 수 있다.
        *   -단점 : 호출 시 인자가 많은 경우 어떤 값이 어떤 필드를 의미하는지 알기 힘들다.
        *   2.설정자(setter)를 이용한 초기화
        *   -장점 : 필드를 초기화 하는 각각의 값들이 어떤 필드를 초기화 하는자 명확히 볼 수 있다.
        *   -단점 : 하나의 인스턴스를 생성 할 때, 한 번의 호춯로 끝나지 않는다.*/

        UserDTO user1 = new UserDTO("user01", "pass01", "조평훈", LocalDateTime.now());
        System.out.println("user1 = " + user1);

        UserDTO user2 = new UserDTO();
        user2.setId("user02");
        user1.setPws("pss02");
        user2.setName("조평훈");
        user2.setEnrollDate(LocalDateTime.now());
        System.out.println("user1 = " + user1);

    }
}
