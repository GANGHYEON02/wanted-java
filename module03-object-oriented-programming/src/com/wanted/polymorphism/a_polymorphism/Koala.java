package com.wanted.polymorphism.a_polymorphism;

import javax.crypto.spec.PSource;
import java.sql.SQLOutput;

public class Koala extends Animal{

    @Override
    public void eat() {
        System.out.println("코알라가 유칼리툽스 잎을 먹습니다.");
    }

    @Override
    public void run() {
        System.out.println("코알라가 점프를 뛰어 아들에게 갑니다.");
    }

    @Override
    public void bark() {
        System.out.println("코알코알");
    }

    public void sleep(){
        System.out.println("코알라가 낮잠을 잡니다.");
    }
}
