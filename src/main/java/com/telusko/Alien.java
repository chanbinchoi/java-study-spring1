package com.telusko;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component // 스프링이 관리할 대상
public class Alien {

    @Value("21") // 필드에 기본값 주입
    private int age;
    private Computer com; // 주입받을 객체

    public Alien() { // Alien 객체 생성 시 실행
        System.out.println("Alien Object Created");
    }

//    @ConstructorProperties({"age", "lap"}) // 생성자 파라미터들이 어떤 속성명(property name) 과 대응되는지 알려줌
//    public Alien(int age, Computer com) {
//        this.age = age;
//        this.lap = lap;
//    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
//        System.out.println("setter called");
        this.age = age;
    }

    public Computer getCom() {
        return com;
    }

    @Autowired // 스프링이 Bean을 자동 연결
    @Qualifier("laptop") // 특정 Bean 직접 선택
    public void setCom(Computer com) {
        this.com = com;
    }

    public void code() {
        System.out.println("Coding");
        com.compile();
    }
}
