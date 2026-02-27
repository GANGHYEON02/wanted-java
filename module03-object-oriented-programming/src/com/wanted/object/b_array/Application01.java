package com.wanted.object.b_array;

public class Application01 {

    public static void main(String[] args) {

        /*im.
            배열이란?
        *  동일한 자료형의 묶음이다.
            여기서 핵심 키포인트는 동일한 자료형
            배열은 heap 영역에 생성이 되며,
            new 키워드는 앞으로 할당 연산자 라고 부르겠다.
            */

        /*im.
        *  배열의 사용 이유
        *   1. 만약 배열을 사용하지 않는다면 변수를 여러 개 만들어야 한다.
        *   2. 각각의 변수는 규칙이 없기 떄문에 반복문을 통한 연속 처리가 불가능하다.
        *   ---
        *   배열의 사용 방법
        *   1. 자료형[] 변수명; 자료형 변수명[] //선언
        *   2. new int[크기]; , {값들},;  //할당
        *   */

        int[] iarr = new int[5];
        System.out.println("iarr = " + iarr);
        System.out.println("iarr 의 길이 = " + iarr.length);

        // 배열에 들어있는 값에 접근하는 방법
        System.out.println(iarr[0]);

        /*im.
        *  중요! heap공간은 값이 비어있을 수 없다.
        *   그러나 우리는 값을 넣은적이 없는데 0이라는 값이 출력되었다.
        *   그렇다는 것은 각 자료형 별 기본값으로 세팅이 된다 라는 것이다.
        *   ------------
        *   정수 : 0
        *   실수 : 0.0
        *   논리 : false
        *   문자 : 유니코드가 뜬다.
        *   참조 : null
        * */

        int[] iarr2 = new int[10];

        // 초기값을 0 세팅하는 이유는? 배열은 0 시작인 인덱스 번호 체계를 갖는다
        for(int i = 0; i < iarr2.length; i++){
            System.out.println("iarr2[" + i + "] 공간의 값 : " + iarr2[i]);
        }

        String[] sarr = new String[5];
        for(int i = 0; i < sarr.length; i++){
            System.out.println("sarr[" + i + "] 공간의 값 : " + sarr[i]);
        }

        //배열의 값에 접근하는 방식: 변수명[공간 번호(인덱스)]
        System.out.println("NullPointerException 발생 : " + sarr[4].length());
    }

}
