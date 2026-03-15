package com.telusko;

import org.springframework.stereotype.Component;

@Component // 스프링이 관리할 대상
public class Laptop implements Computer {
    public Laptop() {
        System.out.println("Laptop Object Created");
    }

    @Override
    public void compile() {
        System.out.println("Compiling using Laptop");
    }
}
