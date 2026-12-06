/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Huseyin
 */

public class AcademicStaff extends User{
    private String title;
    private String faculty;
    
    public AcademicStaff(String id, String name, String email, String title, String faculty){
        super(id, name, email);
        if(title == null || title.isBlank() || faculty == null || faculty.isBlank()){
            throw new IllegalArgumentException("Title and faculty cannot be null or blank");
        }
        this.title = title;
        this.faculty = faculty;
    }
    
    public String getTitle(){
        return this.title;
    }
    
    public String getFaculty(){
        return this.faculty;
    }
    
    public void setTitle(String title) {
    if (title == null || title.isBlank()) {
        throw new IllegalArgumentException("Title cannot be null or blank");
    }
    this.title = title;
    }
    
    public void setFaculty(String faculty) {
    if (faculty == null || faculty.isBlank()) {
        throw new IllegalArgumentException("Faculty cannot be null or blank");
    }
    this.faculty = faculty;
    }
            
    
    @Override
    public int getMaxBorrowLimit(){
        return 10;
    }
    @Override
    public int getBorrowDurationDays(){
        return 30;
    }
    
    @Override
    public String toString() {
    return "AcademicStaff{id='" + getId() + "', name='" + getName() + "', email='" + getEmail() +
           "', title='" + title + "', faculty='" + faculty + "'}";
    }
}
