package com.coco;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity

public class Student {
@Id

    private int SID;
    private  String  Name ;
    private  String Tech;

    public int getSID() {
        return SID;
    }

    public void setSID(int SID) {
        this.SID = SID;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getTech() {
        return Tech;
    }

    public void setTech(String tech) {
        Tech = tech;
    }

    @Override
    public String toString() {
        return "Student{" +
                "Name='" + Name + '\'' +
                ", SID=" + SID +
                ", Tech='" + Tech + '\'' +
                '}';
    }
}
