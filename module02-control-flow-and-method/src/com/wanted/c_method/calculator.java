package com.wanted.c_method;

public class calculator {

    /*im.
    *  계산을 잘 할 수 있는 메서드들의 집합체 */

    //전달 받은 두 수를 비교해서 최솟값 반환하는 메서드
    public int minNumberOf(int first, int second){
        //first에는 100, second에는 50이 들어있는 상태.

        return (first>second) ? second : first;
    }


    //전달 받은 두 수를 비교해서 최댓값 반환하는 메서드
    public static int maxNumberOf(int first, int second){

        return (first>second) ? first : second;
    }

}
