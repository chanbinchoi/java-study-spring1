package com.telusko;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component // 스프링이 관리할 대상
@Primary // 기본 Bean 지정
@Scope("prototype") // 요청할 때마다 새 객체 생성 (singleton: 컨테이너에 객체 1개만 만들어서 공유)
public class Desktop implements Computer {

    public Desktop() {
        System.out.println("Desktop Object Created..");
    }

    @Override
    public void compile() {
        System.out.println("Compiling using Desktop");
    }
}
