/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author Lenovo
 */
public class Person {
    
    private String fullName;
    private String phone;
    private String address;

    public Person(String fullName, String phone, String address) {
        this.fullName = fullName;
        this.phone = phone;
        this.address = address;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            System.out.println("Name cannot be empty");
        } else {
            this.fullName = fullName;
    }
    }

    public void setPhone(String phone) {
            if (phone == null || phone.trim().isEmpty()) {
            System.out.println("Phone cannot be empty");
        } else {
            this.phone = phone;
        }
    }

    public void setAddress(String address) {
          if (address == null || address.trim().isEmpty()) {
            System.out.println("Address cannot be empty");
        } else {
            this.address = address;
        }
    }
    
}
