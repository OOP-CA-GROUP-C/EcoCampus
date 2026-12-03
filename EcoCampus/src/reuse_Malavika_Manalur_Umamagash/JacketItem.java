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
public class JacketItem extends ClothingItem implements Reuse,Serializable{
    
    //variable
    private boolean hooded;
    private boolean waterproof;
    
    //constructor:
    
    //default constructor:

    public JacketItem() {
    }
    
    //overloaded constructor:

    public JacketItem(String size, int id, String title, String condition, String contact, boolean available, String status) {
        super(size, id, title, condition, contact, available, status);
    }
    
    //full constructor:
    public JacketItem(boolean hooded, boolean waterproof, String size, int id, String title, String condition, String contact, boolean available, String status) {
        super(size, id, title, condition, contact, available, status);
        this.hooded = hooded;
        this.waterproof = waterproof;
    }

    //setter 

    public void setHooded(boolean hooded) {
        this.hooded = hooded;
    }

    public void setWaterproof(boolean waterproof) {
        this.waterproof = waterproof;
    }
    
    //getter

    public boolean isHooded() {
        return hooded;
    }

    public boolean isWaterproof() {
        return waterproof;
    }
    
    //own mehtods implemented from Reuse interface
    
    @Override
    public String getCategory(){
        return "Jackets";
    }
    
    @Override
    public String getDetails(){
        String hood;
        if(hooded){
            hood = "Yes";
        }else{
            hood = "No";
        }
        
        String water;
        if(waterproof){
            water = "Yes";
        }else{
            water = "No";
        }
        return "[Title: "+getTitle()+" |Size: "+getSize()+" | Contact: "+getContact()+" |Status: "+getStatus()+" | Waterproof: "+water+" | Hood: "+hood+" ]";//here i didnt use super.getDetails as the getDetails method in the ClothingItem class has [] so it would be messy while adding a new variable 
    }
    
    
}
