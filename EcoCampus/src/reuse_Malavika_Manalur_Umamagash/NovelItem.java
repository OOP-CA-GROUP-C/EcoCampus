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
public class NovelItem extends BookItem implements Reuse, Serializable{
    
    //variable
    
    private boolean hardback;

    //constructor:
    
    //default constructor:

    public NovelItem() {
    }
    
    //overloaded constructor:

    public NovelItem(String author, String genre, int id, String title, String condition, String contact, boolean available, String status) {
        super(author, genre, id, title, condition, contact, available, status);
    }
    
    //full constructor:
    public NovelItem(boolean hardback, String author, String genre, int id, String title, String condition, String contact, boolean available, String status) {
        super(author, genre, id, title, condition, contact, available, status);
        this.hardback = hardback;
    }

    //setter

    public void setHardback(boolean hardback) {
        this.hardback = hardback;
    }

    //getter

    public boolean isHardback() {
        return hardback;
    }

    
    //own mehtods implemented from Reuse interface
    
    @Override
    public String getCategory(){
       return "Novels";
    }
    
    @Override
    public String getDetails(){
        String cover;
        if(hardback){
            cover = "Hardback";
        }else{
            cover = "Paperback";
        }
        return "[Title: "+getTitle()+" |Author: " + getAuthor() + " | Genre: " + getGenre() +" | Contact: " + getContact()+" |Status: "+getStatus()+" |Cover: "+cover+" ]";//here i didnt use super.getDetails as the getDetails method in the BookItem class has [] so it would be messy while adding a new variable
    }
    
}
