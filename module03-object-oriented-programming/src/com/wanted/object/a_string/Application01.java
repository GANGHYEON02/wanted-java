package com.wanted.object.a_string;

public class Application01 {

    public static void main(String[] args) {

        /*im.
        *  자료형은 크게 2가지 종류가 있다.
        *   1. 기본자료형(ex: int, double, boolean 등)
        *   2. 참조자료형
        *   3. 사용자 정의의 자료형
        * */

        /*im.
        *  String 에서 사용되는 다양한 메서드*/
        String str1 = "apple";

        //length() : 길이
        //charAt(index) : 문자열을 문자로 변환 여기서 (index) -> 전달인자
        //index 숫자체계는 0부터 시작
        System.out.println(str1.length());

        //"apple" -> 'a', 'p', 'p', 'l', 'e' 이런식으로 분리
        for(int i = 0; i < str1.length(); i++ ){
            System.out.println("charAt(" + i + ") : " + str1.charAt(i));

        }

        String trimStr = "   java   "; //앞 뒤 공백 3번씩
        System.out.println("공백 자르기 전 확인 #" + trimStr + "#");
        System.out.println("공백 자른 후 확인 #" + trimStr.trim() + "#");

    }

}
