package com.newtenco.blog.practice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/api/hello")
    public HelloResponse hello() {
        return new HelloResponse("안녕하세요", "blog");
    }

    public record HelloResponse(String message, String server) {
    }
}