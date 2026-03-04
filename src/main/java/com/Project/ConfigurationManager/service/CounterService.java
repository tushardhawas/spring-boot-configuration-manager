package com.Project.ConfigurationManager.service;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("Prototype")
public class CounterService {

    private int count = 0;

     public CounterService(){
         System.out.println("CountService Created "+ this.hashCode());
     }

    public void incerement() {
        count++;
    }

    public int getCount(){
         return count;
    }
}
