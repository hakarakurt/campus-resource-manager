/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Huseyin
 */

public abstract class User{
    private final String id;
    private String name;
    private String email;
    
    public User(String id, String name, String email){
        if(id == null || id.isBlank() || name == null || name.isBlank() || email == null || email.isBlank()){
            throw new IllegalArgumentException("User fields cannot be null or blank");
        }
        
        this.id = id;
        this.name = name;
        this.email = email;
    }
    
    public abstract int getMaxBorrowLimit();
    public abstract int getBorrowDurationDays();
    
    public String getId(){
        return this.id;
    }
    
    public String getName(){
        return this.name;
    }
    
    public String getEmail(){
        return this.email;
    }
    
    public void setEmail(String email) {
    if (email == null || email.isBlank()) {
        throw new IllegalArgumentException("Email cannot be null or blank");
    }
    this.email = email;
    }
    
    @Override
    public String toString() {
    return "User{id='" + id + "', name='" + name + "', email='" + email + "'}";
    }
      
}
