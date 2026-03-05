package com.wanted.oop.b_encapsulation.problem_solved;

public class Application {
    public static void main(String[] args) {

        /*im.
           캡슐화 적용 후 앞서 확인한 문제와 비교해본다.
           problem3 번에서는 method를 활용해 필드에 접근하는 것이 아닌
           메서드를 통해서 값을 초기화 했다.
           다만, 여전히 필드에 접근할 수 있따는 것이 마지막 남은 숙제이다.*/


        //1번 몬스터 생성
        Monster monstr1 = new Monster();
        monstr1.setName("또도가스");
        monstr1.setHp(200);

        monstr1.getInfo();

        //2번 몬스터 생성
        Monster monstr2 = new Monster();
        monstr1.setName("갸라도스");
        monstr1.setHp(-200);

        monstr2.getInfo();
        /*im.
        *  문제상황 발생!!
        *   검증되지 않은 값을 넣을때 문제가 발생 할 수 있다.*/


        //3번 몬스터 생성
        Monster monstr3 = new Monster();
        monstr1.setName("피카츄");
        monstr1.setHp(500);

        monstr3.getInfo();

        /*im.
        *  이제 거의 문제가 해결됐다.
        *   다만 아직까지 문제가 되는 부분은
        *   여전히 필드에 접근 할 수 있다는 것이다.*/
       // monstr3.hp=-500;
        //monstr3.getInfo();


    }
}
