package com.wanted.b_collection.b_set;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Application01 {
    public static void main(String[] args) {

        /*im.
         *  Set 자료구조의 특징
         *   1. 요소의 저장 순서를 유지하지 않는다.
         *   2. 같은 요소의 중복저장을 허용하지 않는다(NULL도 단 1개의 NULL만 들어간다.)
         *   */

        //Set를 구현한 HashSet 클래를 가장 많이 사용한다.
        Set<String> hset = new HashSet<>();

        hset.add("java");
        hset.add("DB");
        hset.add("servlet");
        hset.add("Spring");
        //중복허용 금지
        hset.add("grafana");
        hset.add("grafana");

        //출력 순서가 다르게 나오는거는 순서가 없다는 뜻
        System.out.println("hset = " + hset);

        //for(String str : hset){
        //  System.out.println("str = " + str);

        // 값 꺼내는 대표적인 방법
        //Iterator 클래스의 iterator() 메서드 활용해서 연속 처리
        Iterator<String> iter = hset.iterator();

        //hasNext() :  순서가 없는 자료형에서 순회를 할 떄 많이 쓰인다.
        //다음 요소가 있는지를 확인해주는 메서드로 요소가 더 이상 없을떄까지
        //반복을 해준다.
        while (iter.hasNext()) {
            System.out.println(iter.next());
        }
    //}
    }
}
