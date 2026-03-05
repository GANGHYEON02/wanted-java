package com.wanted.inheritance.extend;

//extends 키워드는 클래스 선언부에 작성한다.
public class Capscar extends Car{

    public Capscar(){
        System.out.println("CapsCar의 기본 생성자 호출됨..");
    }

    @Override
    public void run() {
        System.out.println("경찰차는 삐옹삐옹 하면서 달립니다~~~~~~~~");
    }

    @Override
    public void soundHorn() {
        System.out.println("삐엉삐엉 경적을 울립니다 다들 비키세요~~~~~~~~");
    }

    @Override
    public void stop() {
        super.stop();
    }
}
