package com.telusko.config;

import com.telusko.Alien;
import com.telusko.Computer;
import com.telusko.Desktop;
import com.telusko.Laptop;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration // 스프링 설정 클래스
@ComponentScan("com.telusko") // @Component 붙은 클래스들을 자동으로 Bean으로 등록
public class AppConfig {

    @Bean
    public Alien alien(Computer com) {
        Alien obj = new Alien();
        obj.setAge(25);
        obj.setCom(com);
        return obj;
    }

    // @Bean(name = {"com2", "desktop1", "Beast"})
    @Bean
    // @Scope("prototype")
    public Desktop desktop() {
        return new Desktop();
    }

    @Bean
    @Primary // 스프링이 기본 선택지로 이 빈을 우선 사용
    public Laptop laptop() {
        return new Laptop();
    }

}
