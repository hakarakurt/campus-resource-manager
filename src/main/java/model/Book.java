/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Huseyin
 */

public class Book extends LibraryResource implements Borrowable{
    private String author;
    private final String isbn;
    private User currentHolder;
    
    public Book(String resourceId, String title, String author, String isbn){
        super(resourceId, title);
        if(author == null || author.isBlank() || isbn == null || isbn.isBlank()){
            throw new IllegalArgumentException("Author and ISBN cannot be null or blank");
        }
        this.author = author;
        this.isbn = isbn;
        this.currentHolder = null;
    }
    
    @Override public String getResourceType(){ return "Book";}
    
    @Override public void borrow(User user){
        if (user == null){
            throw new IllegalArgumentException("User cannot be null");
        }
        if (!isAvailable()){
            throw new IllegalStateException("Book is already borrowed");
        }
        this.currentHolder = user;
        setAvailable(false);
    }
    
    @Override public void returnResource(){
        this.currentHolder = null;
        setAvailable(true);
    }
    
    public String getAuthor(){
        return this.author;
    }
    
    public String getIsbn(){
        return this.isbn;
    }
    
    public User getCurrentHolder(){
        return this.currentHolder;
    }
    
    @Override
    public String toString() {
    String holderName = (currentHolder != null) ? currentHolder.getName() : "None";
    return "Book{resourceId='" + getResourceId() + "', title='" + getTitle() +
           "', author='" + author + "', isbn='" + isbn +
           "', available=" + isAvailable() + ", currentHolder='" + holderName + "'}";
    }
}
