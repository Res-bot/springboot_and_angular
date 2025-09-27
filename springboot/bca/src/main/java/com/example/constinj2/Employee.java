package com.example.constinj2;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    int id;
    String name;
    Address fullAddress;

    @Override
    public String toString() {
        
        return "[Employee id: " + id + " , name: " + name + " Address: " + fullAddress + " ]";
    }
    
}
