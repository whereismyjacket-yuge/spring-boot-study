package com.example.study;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * アプリの入口（main メソッド）。
 *
 * @SpringBootApplication を付けたクラスから起動すると、
 * Spring Boot がこのパッケージ配下（com.example.study 以下）の
 * @RestController や @Service などを自動で見つけて組み立ててくれる。
 */
@SpringBootApplication
public class StudyApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudyApplication.class, args);
    }
}
