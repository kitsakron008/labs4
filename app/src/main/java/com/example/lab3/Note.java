package com.example.lab3;

import java.util.Date;

public class Note {
    String title;
    String context;
    Date createdDate;

    void getSummary(){
        System.out.println(title+":"+context+"("+createdDate+")");

    }

}
