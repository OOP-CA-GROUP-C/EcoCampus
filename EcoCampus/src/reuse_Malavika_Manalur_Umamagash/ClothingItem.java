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
public class ClothingItem extends ReuseItem implements Reuse,Serializable{
    
    //declaring variable
    private String size;
    
    //constructor:
    
    //default constructor:

    public ClothingItem() {
    }
    
    //overloaded constructor:

    public ClothingItem(int id, String title, String condition, String contact, boolean available, String status) {
        super(id, title, condition, contact, available, status);
    }
    
    //full constructor:

    public ClothingItem(String size, int id, String title, String condition, String contact, boolean available, String status) {
        super(id, title, condition, contact, available, status);
        this.size = size;
    }

   
    
    //setter 

    public void setSize(String size) {
        this.size = size;
    }
    
    //getter

    public String getSize() {
        return size;
    }
    
    @Override
    public String getCategory(){
        return "Clothes";
    }
    
    @Override
    public String getDetails(){
        return "[Title: "+getTitle()+" |Size: "+size+" | Contact: "+getContact()+" |Status: "+getStatus()+" ]";
    }
    
    
    
    
}
