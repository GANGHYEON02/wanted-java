package com.wanted.polymorphism.a_polymorphism;

import java.util.ArrayList;
import java.util.List;

public class Application01 {

    public static void main(String[] args) {

        /*im.
        *  다형성이란?
        *   하나의 인스턴스가 여러가지의 타입을 가질 수 있는 것을 의미한다.
        *   그렇기 떄문에 하나의 타입으로 여러 타입의 인스턴스를 처리할 수 있고
        *   하나의 메서드 호출로 객체별 다른 방법으로 동작하게 할 수 있다.*/

        System.out.println("======================Animal======================");
        Animal animal = new Animal();
        animal.eat();
        animal.bark();
        animal.run();
        System.out.println("======================Animal======================");

        System.out.println("======================Raccoon======================");
        Raccoon raccon = new Raccoon();
        raccon.bark();
        raccon.bite();
        raccon.eat();
        raccon.run();
        System.out.println("======================Raccoon======================");

        System.out.println("======================Koala======================");
        Koala koala = new Koala();
        koala.bark();
        koala.eat();
        koala.run();
        koala.sleep();
        System.out.println("======================Koala======================");

    /* Is - A 관계*/
        Animal a1 = new Raccoon();
        Animal a2 = new Koala();
        //다형성이 적용이 되었다..!
        //Raccoon r1 = new Animal(); -> 안되는 구문

        /*im.
        *  동적 바인딩
        *  컴파일 시점에는 해당 타입의 메소드와 연결 되어 있다가
        * 런타임 시점에 실제 객체가 가진 오버라이딩 된 메소드(koala, raccoon)로 변경되어 동작하는 것을 의미한다.*/
        System.out.println("====================동적 바인딩 확인===================");
        a1.bark();
        a2.bark();


        System.out.println("======================클래스 형변환====================");
        //실제 타입은 animal이기 때문에 raccoon의 고유 기능 사용 불가
        //a1.bite();

        //상속관계가 있어야지만 가능
        ((Raccoon) a1).bite();
        ((Koala) a2).sleep();

        //나중에 이렇게 사용.
        List list = new ArrayList<>();

    }

}
