package com.example.annotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Travel {
    @Autowired
    @Qualifier("bus")
    private Vehicle vehicle;

    public void startJourney(){
        System.out.println(vehicle.speed());
    }
}
