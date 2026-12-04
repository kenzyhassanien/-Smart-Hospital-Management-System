/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author Lenovo
 */
public class Department {
    
    private int departmentId;
    private String departmentName;
    private String description;
    private boolean active;

    public Department(int departmentId, String departmentName, String description, boolean active) {
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.description = description;
        this.active = active;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public String getDescription() {
        return description;
    }

    public boolean isActive() {
        return active;
    }
    
     public void setDepartmentId(int departmentId) {
        if (departmentId <= 0) {
            System.out.println("Invalid Department ID");
        } else {
            this.departmentId = departmentId;
        }
    }
    public void setDepartmentName(String departmentName) {
        if (departmentName == null || departmentName.trim().isEmpty()) {
            System.out.println("Department name cannot be empty");
        } else {
            this.departmentName = departmentName;
        }
    }


    public void setDescription(String description) {
        if (description == null || description.trim().isEmpty()) {
            System.out.println("Description cannot be empty");
        } else {
            this.description = description;
        }
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
