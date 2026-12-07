/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import exception.MaxLimitExceededException;
import exception.ResourceNotAvailableException;
import model.AcademicStaff;
import model.Book;
import model.Student;
import model.StudyRoom;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repository.ResourceRepository;
import repository.UserRepository;

import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Huseyin
 */
public class LibraryServiceTest {
    private UserRepository userRepository;
    private ResourceRepository resourceRepository;
    private LibraryService libraryService;
    
    @BeforeEach
    void setUp() {
        userRepository = new UserRepository();
        resourceRepository = new ResourceRepository();
        libraryService = new LibraryService(userRepository, resourceRepository);

        userRepository.save(new Student("U001", "Huseyin", "huseyin@uni.edu.tr", "240254080", "Computer Engineering"));
        userRepository.save(new AcademicStaff("U002", "Mustafa", "mustafa@uni.edu.tr", "Prof. Dr.", "Engineering"));

        resourceRepository.save(new Book("B001", "Clean Code", "Robert C. Martin", "978-0132350884"));
        resourceRepository.save(new Book("B002", "Effective Java", "Joshua Bloch", "978-0134685991"));
        resourceRepository.save(new Book("B003", "Design Patterns", "GoF", "978-0201633610"));
        resourceRepository.save(new Book("B004", "Refactoring", "Martin Fowler", "978-0134757599"));
        resourceRepository.save(new StudyRoom("R101", "Silent Study Room A", 4));
    }
    
    @Test
    void studentShouldBorrowUpToThreeBooks() {
        libraryService.borrowResource("U001", "B001");
        libraryService.borrowResource("U001", "B002");
        libraryService.borrowResource("U001", "B003");

        assertEquals(3, libraryService.getActiveBorrowCount("U001"));
        assertThrows(MaxLimitExceededException.class, () -> libraryService.borrowResource("U001", "B004"));
    }

    @Test
    void shouldThrowExceptionWhenBookAlreadyBorrowed() {
        libraryService.borrowResource("U001", "B001");
        assertThrows(ResourceNotAvailableException.class, () -> libraryService.borrowResource("U002", "B001"));
    }

    @Test
    void shouldReserveAndCancelStudyRoom() {
        libraryService.reserveRoom("U002", "R101", "10:00-12:00");
        assertFalse(resourceRepository.findById("R101").isAvailable());

        libraryService.cancelRoomReservation("R101");
        assertTrue(resourceRepository.findById("R101").isAvailable());
    }
}
