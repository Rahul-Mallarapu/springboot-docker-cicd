package com.build_deploy_without_compose.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController
{
    @GetMapping("/hello")
    public String helloAPI()
    {
        return "Hello Rahul";
    }
}