package com.wonted.a_basic;

public class Main {

    /*
    * java의 기본 구조 및 실행 방식
    * 모든 java기반의 프로그램은 클래스 안에서 동작한다.
    * main() 메서드가 프로그램의 시작점이 된다.
    * java의 실행 과정
     * 1. java 소스코드(.java) 를 작성한다.*
       2. 컴파일러(javac)를 사용하여 바이트코드(.class)로 변환한다.
3. JVM(java virture machine)이 .class파일을 실행한다.
4. JVM은 바이트 코드를 해석하여 os에서 실행 가능한 기계어로 변환
5. 실행 경과를 출력하거나, 다른 연산을 진행한다.
 */
    /*주요개념
-컴파일(Compile):java -> .class변환(jvm 이 이해할 수 있도록)
-바이트코드() :  JVM 에서 실행 가능한 중간 코드
- JVM : 바이트 코드를 os에 맞는 기계어로 변환하여 실행
 */
   public static void main(String[] args) {

        System.out.println("hello world.");

    }

}
