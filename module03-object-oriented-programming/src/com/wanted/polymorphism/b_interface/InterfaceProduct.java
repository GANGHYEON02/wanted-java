package com.wanted.polymorphism.b_interface;

public interface InterfaceProduct {


    /*im.
    *  인터페이스는 구현부가 있는 메소드를 작성할 수 없다.
    *   또한 생성자 역시 가질 수 없다.*/
    //인터페이스는 구현부가 있는 메서드를 못 쓴다.
  //public void test(){}
    //인터페이스는 생성자를 못 쓴다.
   //ublic InterfaceProduct(){}

    void methodA();

    //스테택 메소드는 은 new가 필요 없기 떄문에 구현부 가능
    static void staticMethod(){
    }

}
