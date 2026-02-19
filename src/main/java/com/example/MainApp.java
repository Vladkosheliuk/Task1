package com.example;

import com.example.config.AppConfig;
import com.example.service.BeverageService;
import com.example.util.PrototypeBean;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        BeverageService service = context.getBean(BeverageService.class);
        service.printData();

        PrototypeBean p1 = context.getBean(PrototypeBean.class);
        PrototypeBean p2 = context.getBean(PrototypeBean.class);

        context.close();
    }
}