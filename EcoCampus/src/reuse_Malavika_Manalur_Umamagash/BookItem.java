/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reuse_Malavika_Manalur_Umamagash;

import java.io.Serializable;

/**
 *
 * @author malavikaumamagash
 */
public class BookItem extends ReuseItem implements Reuse,Serializable{
    
    //declare and create variable
    
    private String author;
    private String genre;
    
    //constructors:
    
    //default constructor:

    public BookItem() {
    }
    
    //overloaded constructor:

    public BookItem(int id, String title, String condition, String contact, boolean available, String status) {
        super(id, title, condition, contact, available, status);
    }
    
    //full constructor:

    public BookItem(String author, String genre, int id, String title, String condition, String contact, boolean available, String status) {
        super(id, title, condition, contact, available, status);
        this.author = author;
        this.genre = genre;
    }
    
    //setters:

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    //getter:

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }
    
    @Override
    public String getCategory(){
        return "Books";
    }
    
    @Override
    public String getDetails(){
        return "[Title: "+getTitle()+" |Author: " + author + " | Genre: " + genre +" | Contact: " + getContact()+" |Status: "+getStatus()+" ]";
    }
 
    
}
