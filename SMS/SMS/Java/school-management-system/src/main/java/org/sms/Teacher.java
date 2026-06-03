package org.sms;

public class Teacher extends Person {
    private String department;

    public Teacher(String id, String name) {
        super(id, name);
    }

    public Teacher(String id, String name, String department) {
        super(id, name);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public void displayInfo() {
        System.out.println("Teacher ID: " + getId() + ", Name: " + getName() + 
            (department != null ? ", Department: " + department : ""));
    }
}