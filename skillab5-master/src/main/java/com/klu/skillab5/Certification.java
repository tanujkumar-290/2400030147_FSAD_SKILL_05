package com.klu.skillab5;

import org.springframework.stereotype.Component;

@Component
public class Certification {


private int id = 101;
private String name = "Spring Certification";
private String dateOfCompletion = "2026-03-01";

public String toString() {
    return "Certification ID: " + id +
           "\nCertification Name: " + name +
           "\nCompletion Date: " + dateOfCompletion;
}


}
