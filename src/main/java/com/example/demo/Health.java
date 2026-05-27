package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class Health {
    String name;
    Integer age;

    public Health() {
        this.name = "none";
        this.age = 18;
    }

    public Health(String name, Integer age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }


    public boolean isEli()
    {
        return this.getAge() >= 18;
    }

}
