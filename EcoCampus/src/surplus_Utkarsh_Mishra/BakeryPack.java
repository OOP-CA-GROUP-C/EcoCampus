/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package surplus_Utkarsh_Mishra;

/**
 *
 * @author UtkarshMishra
 */
public class BakeryPack extends FreshFoodItem {
    
    private int itemCount;
    private String allergenInfo;
    
    //default constructor
    public BakeryPack() {
        super();
        this.category ="Bakery Pack";
        this.itemCount =1;
        this.allergenInfo="none";
    }
    
    //overloaded constructor
    public BakeryPack(String title, double discountedPrice, String pickupDeadline,int itemCount, String allergenInfo) {
        super(title, "Bakery Pack", discountedPrice, pickupDeadline);
        this.itemCount = itemCount;
        this.allergenInfo = allergenInfo;
    }
    
    //full constructor
    public BakeryPack( int id, String title, double discountedPrice, String pickupDeadline, String status, boolean sameDayPickup,int itemCount, String allergenInfo) {
        super(id, title, "Bakery Pack", discountedPrice, pickupDeadline, status, sameDayPickup);
        this.itemCount = itemCount;
        this.allergenInfo = allergenInfo;
    }
    
    //setters and getters
    public int getItemCount() {
        return itemCount;
    }

    public void setItemCount(int itemCount) {
        this.itemCount = itemCount;
    }

    public String getAllergenInfo() {
        return allergenInfo;
    }

    public void setAllergenInfo(String allergenInfo) {
        this.allergenInfo = allergenInfo;
    }
    
    //overriding methods    
    @Override
    public double calculateMoneySaved() {
        double estimatedFullPrice = itemCount * 2.50; //assuming price for bakerypack to be 2.50
        double saved = estimatedFullPrice - discountedPrice;
        if (saved < 0) {
            saved = 0.0;
        }
        return saved;
    }
    
    @Override
    public double calculateWastePreventedKg() {
        return itemCount * 0.15;  //assuming weight to be 0.15 on avg
    }

    @Override
    public String getDetails() {
        return super.getDetails()+ " | Items: " + itemCount + " | Allergens: " + allergenInfo;
    }

    @Override
    public String toFileString() {
        return "BakeryPack;" + id + ";" + title + ";" + discountedPrice + ";" + pickupDeadline + ";" + status + ";" + sameDayPickup + ";" + itemCount + ";" + allergenInfo;
    }
    
    
}
