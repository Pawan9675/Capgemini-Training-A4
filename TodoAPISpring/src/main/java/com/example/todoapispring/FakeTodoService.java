package com.example.todoapispring;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

//@Component
@Service("fakeTodoService")
public class FakeTodoService implements TodoService{
    @TimeMonitor
    @Override
    public String doSomething() {
        for (int i = 0; i < 1000000000; i++) {}
        return "Something...";
    }
}
