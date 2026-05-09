package com.example.firstapi.Service;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class HelloService {
    public String  sayHelloService()
    {
        return "Hello World! Service";
    }
}
