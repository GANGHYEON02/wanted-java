package com.wanted.oop.b_encapsulation.problem2;

import com.wanted.oop.b_encapsulation.problem1.Monster;

public class Application {
    public static void main(String[] args) {

        /*im.
           캡슐화 적용 전 발생할 수 있는 문제(2)*/

        /*im.
        *  필드에 바로 접근할 때 발생될 수 있는 문제 확인
        *   Monster클래스의 변수명을 수정하자마자, 변수를 사용하고 있는 코드에서 동시 다발적으로 에러가 발생한다.
        *   ->작은 변경이 사용하는 다른 여러 곳의 변경도 함계 초래한다.*/
        //1번 몬스터 생성

        /*Monster monstr1 = new Monster();
        monstr1.name = "또도가스";
        monstr1.hp = 200;

        System.out.println("monster1.name = " + monstr1.name);
        System.out.println(" monster1.hp = " + monstr1.hp);

        //2번 몬스터 생성
        Monster monstr2 = new Monster();
        monstr2.name = "갸리도스";
        monstr2.hp = -200;*/
        /*im.
        *  문제상황 발생!!
        *   검증되지 않은 값을 넣을때 문제가 발생 할 수 있다.*/

        /*System.out.println("monster1.name = " + monstr2.name);
        System.out.println(" monster1.hp = " + monstr2.hp);

        //3번 몬스터 생성
        Monster monstr3 = new Monster();
        monstr3.name = "피카츄";
        monstr3.setHp(-200);

        System.out.println("monster1.name = " + monstr3.name);
        System.out.println(" monster1.hp = " + monstr3.hp);*/

    }
}
