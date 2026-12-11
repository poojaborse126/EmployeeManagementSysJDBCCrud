
package com.test;

public class Employee {

    private int eid;
    private String name;
    private String email;
    private long mobile;
    private String department;
    private String designation;
    private double salary;
    private String city;
    private int experience;
    private int age;

    // Default Constructor
    public Employee() {

    }

    
    public Employee(int eid, String name, String email, long mobile,
            String department, String designation, double salary,
            String city, int experience, int age) {

        this.eid = eid;
        this.name = name;
        this.email = email;
        this.mobile = mobile;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
        this.city = city;
        this.experience = experience;
        this.age = age;
    }

    

    public int getEid() {
        return eid;
    }

    public void setEid(int eid) {
        this.eid = eid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public long getMobile() {
        return mobile;
    }

    public void setMobile(long mobile) {
        this.mobile = mobile;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Employee [eid=" + eid + ", name=" + name
                + ", email=" + email + ", mobile=" + mobile
                + ", department=" + department
                + ", designation=" + designation
                + ", salary=" + salary + ", city=" + city
                + ", experience=" + experience + ", age=" + age + "]";
    }
}

