package com.wanted.oop.d_constructor.use;

import java.time.LocalDateTime;

public class UserDTO {

    private String id;
    private String pws;
    private String name;
    private LocalDateTime enrollDate;



    public UserDTO(){
        System.out.println("UserDTO의 기본 생성자 호출됨");
    }



    public UserDTO(String id, String pws, String name, LocalDateTime enrollDate) {
        this.id = id;
        this.pws = pws;
        this.name = name;
        this.enrollDate = enrollDate;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPws() {
        return pws;
    }

    public void setPws(String pws) {
        this.pws = pws;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getEnrollDate() {
        return enrollDate;
    }

    public void setEnrollDate(LocalDateTime enrollDate) {
        this.enrollDate = enrollDate;
    }

    @Override
    public String toString() {
        return "UserDTO{" +
                "id='" + id + '\'' +
                ", pws='" + pws + '\'' +
                ", name='" + name + '\'' +
                ", enrollDate=" + enrollDate +
                '}';
    }
}
