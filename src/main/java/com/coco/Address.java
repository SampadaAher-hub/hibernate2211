package com.coco;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name= "Student Address")

public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "address_ID")
    private int addressID;
    @Column(length = 50,name = "Street")
    private String Street;
    @Column(length = 100,name = "City")
    private String city ;
    @Column(name = "is_Open")
    private boolean isOpen;
    @Transient
    private double x;
    @Temporal(TemporalType.DATE)
    private Date adddate;
@Lob
    private byte[] image ;
    public Address() {
        super();
    }

    public Address(String city, int addressID, byte[] image, boolean isOpen, String street, double x) {
        this.city = city;
        this.addressID = addressID;
        this.image = image;
        this.isOpen = isOpen;
        Street = street;
        this.x = x;
    }

    public Address(Date adddate) {
        this.adddate = adddate;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getAddressID() {
        return addressID;
    }

    public void setAddressID(int addressID) {
        this.addressID = addressID;
    }

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    public boolean isOpen(boolean b) {
        return isOpen;
    }

    public void setOpen(boolean open) {
        isOpen = open;
    }

    public String getStreet() {
        return Street;
    }

    public void setStreet(String street) {
        Street = street;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public Date getAdddate() {
        return adddate;
    }

    public void setAdddate(Date adddate) {
        this.adddate = adddate;
    }
}
