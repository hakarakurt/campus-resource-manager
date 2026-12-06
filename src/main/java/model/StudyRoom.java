/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Huseyin
 */

public class StudyRoom extends LibraryResource implements Reservable{
    private int capacity;
    private User reservedBy;
    private String reservedTimeSlot;
    
    public StudyRoom(String resourceId, String title, int capacity){
        super(resourceId, title);
        if (capacity <= 0){
            throw new IllegalArgumentException("Capacity must be greater than zero");
        }
        this.capacity = capacity;
        this.reservedBy = null;
        this.reservedTimeSlot = null;
    }
    
    @Override public String getResourceType(){ return "Study Room"; }
    
    @Override public void reserve(User user, String timeSlot){
        if (user == null || timeSlot == null || timeSlot.isBlank()){
            throw new IllegalArgumentException("User and time slot cannot be null or blank");
        }
        if (!isAvailable()){
            throw new IllegalStateException("Study room is already reserved");
        }
        this.reservedBy = user;
        this.reservedTimeSlot = timeSlot;
        setAvailable(false);
    }
    
    @Override public void cancelReservation(){
        this.reservedBy = null;
        this.reservedTimeSlot = null;
        setAvailable(true);
    }
    
    public int getCapacity(){
        return this.capacity;
    }
    
    public User getReservedBy(){
        return this.reservedBy;
    }
    
    public String getReservedTimeSlot(){
        return this.reservedTimeSlot;
    }
    
    @Override
    public String toString() {
    String reserverName = (reservedBy != null) ? reservedBy.getName() : "None";
    String slot = (reservedTimeSlot != null) ? reservedTimeSlot : "None";
    return "StudyRoom{resourceId='" + getResourceId() + "', title='" + getTitle() +
           "', capacity=" + capacity + ", available=" + isAvailable() +
           ", reservedBy='" + reserverName + "', timeSlot='" + slot + "'}";
    }
    
}
