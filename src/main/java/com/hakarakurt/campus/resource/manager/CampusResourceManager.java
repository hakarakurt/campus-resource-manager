/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.hakarakurt.campus.resource.manager;
import model.User;
import model.Student;
import model.AcademicStaff;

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
    }
}
