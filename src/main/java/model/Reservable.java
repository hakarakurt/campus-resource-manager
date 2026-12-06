/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package model;

/**
 *
 * @author Huseyin
 */
public interface Reservable {
    void reserve(User user, String timeSlot);
    void cancelReservation();
}
