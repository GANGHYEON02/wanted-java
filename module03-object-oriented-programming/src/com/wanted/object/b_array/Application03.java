package com.wanted.object.b_array;

public class Application03 {

    public static void main(String[] args) {

        //출력예시 : 당신이 뽑은 카드는 SPADE ACE입니다.
        //필요한 값 : 카드넘버, 문양

        String[] shape = {"SPADE", "CLOVER", "HEART", "DIAMOND"};
        String[] number = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "JACK", "QQUEEN", "KING", "ACE"};

        //Math 클래스 -> 수학적 요소(합계, 평균, 올림, 내림 등등)
        //우리같은 수학을 싫어하는 사람들을 위해 개발자들이 미리 만듦
        int randomshape = (int)(Math.random() * shape.length);
        System.out.println("randomshape = " + randomshape);
        int randomnumber = (int)(Math.random() * number.length);
        System.out.println("randomnumber = " + randomnumber);

        System.out.println("당신이 뽑은 카드는 " + shape[randomshape] + " " + number[randomnumber] + " 입니다.");
        

    }

}
