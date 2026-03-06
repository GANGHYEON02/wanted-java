package com.wanted.a_generic.b_use.run;

import com.wanted.a_generic.b_use.*;


public class Application02 {

    public static void main(String[] args) {

        /*im.
        *  와일드 카드
        *   제네릭 클래스 타입의 객체를 메서드의 매개변수로 전달 받을때
        *  그 객체의 타입 변수를 제한할 수 있다.
        *   <?> : 제한  없음
        *   <? extends Type> : 와일드카드 상한 제한
        *   <? super Type> : 와일드카드 하한 제한
        *  */


        WiledcardFarm wfarm = new WiledcardFarm();
        wfarm.anyTime(new RabbitFarm<Rabbit>(new Rabbit()));
        wfarm.anyTime(new RabbitFarm<Bunny>(new Bunny()));
        wfarm.anyTime(new RabbitFarm<DrunkenBunny>(new DrunkenBunny()));

        System.out.println("===========================================");
        //wfarm.extendsType(new RabbitFarm<Rabbit>(new Rabbit()));
        wfarm.extendsType(new RabbitFarm<Bunny>(new Bunny()));
        wfarm.extendsType(new RabbitFarm<DrunkenBunny>(new DrunkenBunny()));

        System.out.println("===========================================");
        wfarm.superType(new RabbitFarm<Rabbit>(new Rabbit()));
        wfarm.superType(new RabbitFarm<Bunny>(new Bunny()));
       //wfarm.superType(new RabbitFarm<DrunkenBunny>(new DrunkenBunny()));

        System.out.println("=============================================");
        wfarm.extendsType(new SnakeFarm<Snake>(new Snake()));
        wfarm.extendsType(new SnakeFarm<SnakeSon>(new SnakeSon()));
        Animal.am();

    }

}
