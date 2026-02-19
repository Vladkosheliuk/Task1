package com.example.lifecycle;

public class LifecycleBean {
    public void init() {
        System.out.println("INIT called");
    }

    public void destroy() {
        System.out.println("DESTROY called");
    }
}
