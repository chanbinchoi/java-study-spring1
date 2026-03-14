package com.telusko;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App
{
    public static void main( String[] args )
    {
        // XML 설정 파일을 읽어서 스프링 컨테이너를 생성
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");

        // 스프링 컨테이너 안에 들어 있는 "alien"이라는 이름의 빈을 가져옴
        // Alien 타입으로 바꾸기 위해 형변환
//        Alien obj = (Alien) context.getBean("alien");

        // 가져온 Alien 객체의 code() 메서드를 실행
//        obj.code();
    }
}