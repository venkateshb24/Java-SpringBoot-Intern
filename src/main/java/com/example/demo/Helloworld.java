package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@Controller
@ResponseBody
public class Helloworld {
    private final Environment environment;

    @Autowired
    Health h;

    @Value("${spring.application.name}")
    private String appName;

    public Helloworld(Environment environment){
        this.environment=environment;
    }
    @GetMapping("/helloworld")
    public String helloWorld() {
        return "Hello World";
    }
    @GetMapping("/env")
    public String getEnvironmentVariables(){
        String port =environment.getProperty("server.port");
        return "App Name: "+ appName + ",port:" + port + " " + h.isEli();
    }
}