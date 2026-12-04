/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package managers;

import java.util.ArrayList;
import models.Department;

/**
 *
 * @author Lenovo
 */
public class DepartmentManager {
    
    private ArrayList<Department> departments;

    public DepartmentManager(ArrayList departments) {
        this.departments = departments;
    }

    public ArrayList<Department> getDepartments() {
        return departments;
    }
    
     public void addDepartment(Department department) {

        if (department == null) {
            System.out.println("Department cannot be null");
            return;
        }

        if (findDepartmentById(department.getDepartmentId()) != null) {
            System.out.println("Department ID already exists");
            return;
        }
        
            departments.add(department);
        System.out.println("Department added successfully");
    }
     
     public Department findDepartmentById(int departmentId) {

        for (Department department : departments) {

            if (department.getDepartmentId() == departmentId) {
                return department;
            }
        }

        return null;
    }
     
         public void deleteDepartment(int departmentId) {

        Department department = findDepartmentById(departmentId);

        if (department == null) {
            System.out.println("Department not found");
            return;
        }

        departments.remove(department);
        System.out.println("Department deleted successfully");
    }
         
      public ArrayList<Department> getActiveDepartments() {

        ArrayList<Department> activeDepartments = new ArrayList<>();

        for (Department department : departments) {

            if (department.isActive()) {
                activeDepartments.add(department);
            }
        }

        return activeDepartments;
    }    
         
    
}
