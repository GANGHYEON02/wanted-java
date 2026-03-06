package com.wanted.b_fileio;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Application02 {
    public static void main(String[] args) {


        /*im.
         *  try()*/

        Scanner sc = new Scanner(System.in);
        System.out.print("저장할 메시지 입력해주세요!! : ");
        String msg = sc.nextLine();

        /*im.
        *  try()구문은 기존 try-catch구문을 발전시킨 구문이며,
        *   finally 블럭에서 사용한 자원을 해제하는것이 필수였지만,
        *   try()를 사용하게 되면, 사용한 리소스를 finally블럭 없이
        *   자동으로 세팅해준다. */

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("user_input"))) {
            writer.write("사용자 입력 : " + msg);
            writer.write("작성시간 : " + java.time.LocalDateTime.now());
            writer.flush();
            System.out.println("사용자의 입력 데이터 저장 완료!!");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
