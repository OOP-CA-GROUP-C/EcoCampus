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
public class TextbookItem extends BookItem implements Reuse,Serializable {
    
    //variable
    
    private String subject;
    private int edition;
    
    //constructor:
    
    //default constructor:

    public TextbookItem() {
    }
    
    
    //overloaded constructor:

    public TextbookItem(String author, String genre, int id, String title, String condition, String contact, boolean available, String status) {
        super(author, genre, id, title, condition, contact, available, status);
    }
    
    //full constructor:
    public TextbookItem(String subject, int edition, String author, String genre, int id, String title, String condition, String contact, boolean available, String status) {
        super(author, genre, id, title, condition, contact, available, status);
        this.subject = subject;
        this.edition = edition;
    }

    //setter

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setEdition(int edition) {
        this.edition = edition;
    }
    
    //getter

    public String getSubject() {
        return subject;
    }

    public int getEdition() {
        return edition;
    }
    
    //own mehtods for category and details for the particular category
    
    @Override
    public String getCategory(){
        return "Textbooks";
    }
    
    
    
    @Override
    public String getDetails(){
        return  "[Title: "+getTitle()+" |Author: " + getAuthor() +" | Contact: " + getContact()+" |Status: "+getStatus()+" | Subject: "+subject+" | Edition: "+edition+" ]";//here i didnt use super.getDetails as the getDetails method in the BookItem class has [] so it would be messy while adding a new variable  
    }
    
    
    
    
}
