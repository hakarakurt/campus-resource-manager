/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.hakarakurt.campus.resource.manager;

import exception.ResourceNotFoundException;
import model.AcademicStaff;
import model.Book;
import model.Student;
import model.StudyRoom;
import model.User;
import repository.ResourceRepository;
import repository.UserRepository;

/**
 *
 * @author Huseyin
 */
public class CampusResourceManager {

    public static void main(String[] args) {
        User u1 = new Student("U001", "Huseyin", "huseyin@uni.edu.tr", "240254080", "Computer Engineering");
        User u2 = new AcademicStaff("U002", "Mustafa", "mustafa@uni.edu.tr", "Prof. Dr.", "Engineering");
        
        System.out.println(u1);
        System.out.println("Student Limit: " + u1.getMaxBorrowLimit() + " | Time: " + u1.getBorrowDurationDays());

        System.out.println(u2);
        System.out.println("Academic Staff Limit: " + u2.getMaxBorrowLimit() + " | Time: " + u2.getBorrowDurationDays());
        
        Book book1 = new Book("B001", "Clean Code", "Robert C. Martin", "978-0132350884");
        StudyRoom room1 = new StudyRoom("R101", "Silent Study Room A", 4);
        
        book1.borrow(u1);
        System.out.println(book1);
        book1.returnResource();
        System.out.println("After return: " + book1);

        room1.reserve(u2, "14:00-16:00");
        System.out.println(room1);
        room1.cancelReservation();
        System.out.println("After cancel: " + room1);    
        
        System.out.println("\n--- Repository Tests ---");
        UserRepository userRepo = new UserRepository();
        ResourceRepository resourceRepo = new ResourceRepository();

        userRepo.save(u1);
        userRepo.save(u2);
        resourceRepo.save(book1);
        resourceRepo.save(room1);

        System.out.println("Found User: " + userRepo.findById("U001"));
        System.out.println("Total Resources: " + resourceRepo.findAll().size());

        try {
            resourceRepo.findById("B999");
        } catch (ResourceNotFoundException e) {
            System.out.println("Caught expected exception: " + e.getMessage());
        }
    }
}
