package com.example.springtoy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 프로젝트의 시작점인 메인 클래스입니다.
 * @SpringBootApplication: 스프링 부트의 자동 설정, 컴포넌트 스캔(Bean 등록) 등을 활성화합니다.
 */
@SpringBootApplication
public class SpringToyApplication {

    public static void main(String[] args) {
        // 애플리케이션을 구동합니다.
        SpringApplication.run(SpringToyApplication.class, args);
    }

}
