package com.wanted.b_collection.a_list.run;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class Application01 {

    public static void main(String[] args) {

        /*im.
        *  Collection Framework
        *   1.List
        *   - 순서 있는 데이터 집합으로 데이터의 중복을 허용한다.
        *   2.Set
        *   - 순서 없는 데이터의 집합으로 데이터의 중복을 허용하지 않는다.
        *   3.Map
        *   - 키와 값 한 쌍으로 이루어지는 데이터 집합이다.
        *   - key 는 set 방식으로 관리가 되어 있기 떄문에 중복이 허용되지 않는다.
        *   */


        /*im.
        *  ArrayList는 가장 많이 사용되는 컬렉션의 클래스이다.
        *   내부적으로는 배열의 특징을 가지고 있으며, 배열의 특징이기 때문에
        *   인덱스를 이용해 각 공간의 값에 접근할 수 있다.*/

        List list = new ArrayList();
        //List list = new ArrayList();
        //이렇게만 두면 10칸짜리 공간이 뜸

        list.add("apple");
        list.add("apple");
        list.add(123);
        list.add(new Date());
        list.add(123.123);

        System.out.println("list = " + list);

        System.out.println("list의 사이즈 : "+ list.size());

        for(int i = 0; i<list.size(); i++){
            //list안의 값 꺼내는 방법
            System.out.println(i+" : " +list.get(i));
//          정지훈 왔다감
        }
        
        list.add(1,"banana");
        System.out.println("list = " + list);
        
        list.remove(2);
        System.out.println("list = " + list);

        System.out.println("=======================구분선=============================");
        //제네릭 개념을 사용해서 String값만 들어가는 list생성
        List<String> StringList = new ArrayList<>();
        StringList.add("a");
        StringList.add("c");
        StringList.add("d");
        StringList.add("b");
        System.out.println("StringList = " + StringList);

        //정렬이 되었다..!
        //정렬 기준은 알파벳 오름차순
        Collections.sort(StringList);
        System.out.println("StringList = " + StringList);




    }

}
