package com.examly.springapp.aop;

import java.io.File;
import java.io.IOException;

import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Aspect
@Component
public class LoggingAspect {

    @PostConstruct
    public void createLogFile() {
        try {
            File dir = new File("logs");
            if (!dir.exists()) {
                dir.mkdir();
            }

            File file = new File("logs/application.log");
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
