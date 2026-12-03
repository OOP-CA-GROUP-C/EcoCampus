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
public class FootwearItem extends ClothingItem implements Reuse,Serializable {
    
    //variable
    
    private double shoeSize;
    private String fType;
    
    //constructor:
    
    //default constructor:

    public FootwearItem() {
    }
    
    //overloaded constructor:

    public FootwearItem(String size, int id, String title, String condition, String contact, boolean available, String status) {
        super(size, id, title, condition, contact, available, status);
    }
    
    //full constructor:

    public FootwearItem(double shoeSize, String fType, String size, int id, String title, String condition, String contact, boolean available, String status) {
        super(size, id, title, condition, contact, available, status);
        this.shoeSize = shoeSize;
        this.fType = fType;
    }
    
    //setter

    public void setShoeSize(double shoeSize) {
        this.shoeSize = shoeSize;
    }

    public void setFType(String fType) {
        this.fType = fType;
    }
    
    //getter

    public double getShoeSize() {
        return shoeSize;
    }

    public String getFType() {
        return fType;
    }
    
    //own mehtods implemented from Reuse interface
    
    @Override
    public String getCategory(){
        return "Footwears";
    }
    
    @Override
    public String getDetails(){
        return "[Title: "+getTitle()+" |Contact: "+getContact()+" |Status: "+getStatus()+" |Shoe Size: " + shoeSize +" Type: "+fType+" ]";//here i didnt use super.getDetails as the getDetails method in the ClothingItem class has [] so it would be messy while adding a new variable
    }
    
    
}
