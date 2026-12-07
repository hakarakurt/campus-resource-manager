/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import exception.MaxLimitExceededException;
import exception.ResourceNotAvailableException;
import model.Book;
import model.Borrowable;
import model.LibraryResource;
import model.Reservable;
import model.User;
import repository.ResourceRepository;
import repository.UserRepository;

/**
 *
 * @author Huseyin
 */
public class LibraryService {
    
    private final UserRepository userRepository;
    private final ResourceRepository resourceRepository;
    
    public LibraryService(UserRepository userRepository, ResourceRepository resourceRepository) {
        if (userRepository == null || resourceRepository == null) {
            throw new IllegalArgumentException("Repositories cannot be null");
        }
        this.userRepository = userRepository;
        this.resourceRepository = resourceRepository;
    }
    
    public int getActiveBorrowCount(String userId) {
        int count = 0;
        for (LibraryResource resource : resourceRepository.findAll()) {
            if (resource instanceof Book book) {
                if (!book.isAvailable() && book.getCurrentHolder() != null
                        && book.getCurrentHolder().getId().equals(userId)) {
                    count++;
                }
            }
        }
        return count;
    }
    
    public void borrowResource(String userId, String resourceId) {
        User user = userRepository.findById(userId);
        LibraryResource resource = resourceRepository.findById(resourceId);

        if (!(resource instanceof Borrowable borrowable)) {
            throw new IllegalArgumentException("This resource cannot be borrowed: " + resource.getTitle());
        }
        if (!resource.isAvailable()) {
            throw new ResourceNotAvailableException("Resource is currently not available: " + resource.getTitle());
        }
        if (getActiveBorrowCount(userId) >= user.getMaxBorrowLimit()) {
            throw new MaxLimitExceededException("User " + user.getName() + " has reached the maximum borrow limit of " + user.getMaxBorrowLimit());
        }

        borrowable.borrow(user);
    }

    public void returnResource(String resourceId) {
        LibraryResource resource = resourceRepository.findById(resourceId);

        if (!(resource instanceof Borrowable borrowable)) {
            throw new IllegalArgumentException("This resource cannot be returned: " + resource.getTitle());
        }
        borrowable.returnResource();
    }
    
    public void reserveRoom(String userId, String resourceId, String timeSlot){
        User user = userRepository.findById(userId);
        LibraryResource resource = resourceRepository.findById(resourceId);
        
        if (!(resource instanceof Reservable reservable)) {
            throw new IllegalArgumentException("This resource cannot be reserved: " + resource.getTitle());
        }
        
        if (!resource.isAvailable()) {
            throw new ResourceNotAvailableException("Study room is currently not available: " + resource.getTitle());
        }
        reservable.reserve(user, timeSlot);
    }
    
    public void cancelRoomReservation(String resourceId) {
        LibraryResource resource = resourceRepository.findById(resourceId);

        if (!(resource instanceof Reservable reservable)) {
            throw new IllegalArgumentException("This resource cannot be cancelled: " + resource.getTitle());
        }

        reservable.cancelReservation();
    }
    
}
