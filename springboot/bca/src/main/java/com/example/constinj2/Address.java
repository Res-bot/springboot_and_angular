package com.example.constinj2;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Address {
    String city;
    String state;

    @Override
    public String toString() {
        
        return "[City: " + city + ", State: " + state +" ]";
    }
}
