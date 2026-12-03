package com.example.demo.config;

import org.springframework.stereotype.Component;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;

@Component
public class SetupDataLoader implements ApplicationListener<ContextRefreshedEvent> {

    @Override 
    public void onApplicationEvent(ContextRefreshedEvent event);{
        
    }

}