package com.telusko;

import com.telusko.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {

        // 자바 설정 클래스(AppConfig)를 읽어서 빈을 등록
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        Alien obj1 = context.getBean(Alien.class);
        System.out.println(obj1.getAge());
        obj1.code();

//        Desktop dt = context.getBean(Desktop.class);
//        dt.compile();
//
//        Desktop dt1 = context.getBean(Desktop.class);
//        dt.compile();

/*
        *** xml 방식 ***

        // xml 설정 파일을 읽어서 스프링 컨테이너를 생성
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");

        // 스프링 컨테이너 안에 들어 있는 "alien"이라는 이름의 빈을 가져옴
        Alien obj1 = (Alien) context.getBean("alien1", Alien.class);
        obj1.setAge(21);
        System.out.println(obj1.getAge());

        // 가져온 Alien 객체의 code() 메서드를 실행
        obj1.code();

        Alien obj2 = (Alien) context.getBean("alien1");
        System.out.println(obj2.age);
        obj2.code();

        Computer com = context.getBean(Computer.class);

        Desktop obj = context.getBean(Desktop.class);
*/
    }
}