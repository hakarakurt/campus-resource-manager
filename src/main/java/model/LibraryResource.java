/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Huseyin
 */

public abstract class LibraryResource{
    private final String resourceId;
    private String title;
    private boolean available;
    
    public LibraryResource(String resourceId, String title){
        if (resourceId == null || resourceId.isBlank() || title == null || title.isBlank()){
            throw new IllegalArgumentException("Resource ID and title cannot be null or blank");
        }
        this.resourceId = resourceId; 
        this.title = title; 
        this.available = true;
    }
    
    public abstract String getResourceType();
    
    public String getResourceId(){
        return this.resourceId;
    }
    
    public String getTitle(){
        return this.title;
    }
    
    public boolean isAvailable(){
        return this.available;
    }
    
    protected void setAvailable(boolean available){
        this.available = available;
    }
    
    @Override
    public String toString(){
        return "LibraryResource{resourceId: " + getResourceId() + ", title: " + getTitle() + ", avaible: " + isAvailable() + "}";
    }
}
