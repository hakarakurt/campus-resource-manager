/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Huseyin
 */

public class Student extends User{  
    private final String studentNumber;
    private String department;
    
    public Student(String id, String name, String email, String studentNumber, String department){
        super(id, name, email);
        if(studentNumber == null || studentNumber.isBlank() || department == null || department.isBlank()){
            throw new IllegalArgumentException("Student number and department cannot be null or blank");
        }
        this.studentNumber = studentNumber;
        this.department = department;
    }
    
    public String getStudentNumber(){
        return this.studentNumber;
    }
    
    public String getDepartment(){
        return this.department;
    }
    
    public void setDepartment(String department) {
    if (department == null || department.isBlank()) {
        throw new IllegalArgumentException("Department cannot be null or blank");
    }
    this.department = department;
    }
    
    @Override
    public int getMaxBorrowLimit(){
        return 3;
    }
    @Override
    public int getBorrowDurationDays(){
        return 14;
    }
    
    @Override
    public String toString() {
    return "Student{id='" + getId() + "', name='" + getName() + "', email='" + getEmail() +
           "', studentNumber='" + studentNumber + "', department='" + department + "'}";
    }
}
