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
public abstract class ReuseItem implements Reuse, Serializable{
    //declare and creating variables
    protected int id;
    protected String title;
    protected String condition;
    protected String contact;
    protected boolean available = true;
    protected String status;
    
    //constructors:
    
    //default constructor:

    public ReuseItem() {
    }
    
    //overloaded constructor:

    public ReuseItem(int id, String title, String condition, String contact, boolean available, String status) {
        this.id = id;
        this.title = title;
        this.condition = condition;
        this.contact = contact;
        this.available = available;
        this.status = status;
    }

    
    
    //setters

    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    //getters

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCondition() {
        return condition;
    }

    public String getContact() {
        return contact;
    }
    

    public boolean isAvailable() {
        return available;
    }

    //so getStatus method returns the status of availability and returns the string based on the available variable  
    public String getStatus(){
        
        if(available){
            return "Available";
        }else{
            return "Not Available";
        }      
    }
    
    @Override
    public abstract String getCategory();
    
    @Override
    public abstract String getDetails();

        
        
        
    
    
}
