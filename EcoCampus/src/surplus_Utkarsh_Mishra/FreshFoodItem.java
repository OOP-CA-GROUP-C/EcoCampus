/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package surplus_Utkarsh_Mishra;

/**
 *
 * @author UtkarshMishra
 */
public abstract class FreshFoodItem extends SurplusItem {
    
    protected boolean sameDayPickup;
    
    //default constructor
    public FreshFoodItem(){
        super();
        this.sameDayPickup= true;
    }
    
    //overlaoded constructor
    public FreshFoodItem(String title, String category, double discountedPrice, String pickupDeadline){
        super(title,category,discountedPrice,pickupDeadline);
        this.sameDayPickup= true;
    }
    
    //full constructor
    public FreshFoodItem(int id,String title, String category, double discountedPrice, String pickupDeadline, String status , boolean sameDayPickup){
        super(id,title,category,discountedPrice,pickupDeadline,status);
        this.sameDayPickup= sameDayPickup;
    }

    public boolean isSameDayPickup() {
        return sameDayPickup;
    }

    public void setSameDayPickup(boolean sameDayPickup) {
        this.sameDayPickup = sameDayPickup;
    }
    
    
    //sameDayPickup is a boolean so easy to see if yes or no 
    @Override
    public String getDetails() {
        String pickupText;
        if (sameDayPickup) {
            pickupText = "Yes";
        } else {
            pickupText = "No";
        }
        return super.getDetails() + " | Same-Day Pickup: " + pickupText;
    }
    
}
