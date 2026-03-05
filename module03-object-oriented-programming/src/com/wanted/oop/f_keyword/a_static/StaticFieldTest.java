package com.wanted.oop.f_keyword.a_static;

public class StaticFieldTest {

    private  int nonStaticCount;
    private static int staticCount;

    public int getNonStaticCount() {
        return nonStaticCount;
    }

    public static int getStaticCount() {
        return staticCount;
    }

    public StaticFieldTest(){

    }
    /*각 필드를 호출 시마다 1씩 증가시키는 용도의 메서드*/
    public void increaseNonStatic(){
        this.nonStaticCount++;
    }

    public void increaseStatic(){
        //클래스명.변수명
        StaticFieldTest.staticCount++;
    }

}
