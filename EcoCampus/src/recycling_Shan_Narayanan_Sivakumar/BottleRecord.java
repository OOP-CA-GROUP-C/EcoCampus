/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recycling_Shan_Narayanan_Sivakumar;

import java.io.Serializable;

/**
 *
 * @author Shan Narayanan
 */
public class BottleRecord extends PlasticRecord implements Serializable{
    //declare variables
    private boolean capOn;
    private String material;

    //overloaded constructor
    public BottleRecord(boolean capOn, String material, int id, String date, double weightKg) {
        super(id, date, weightKg);
        this.capOn = capOn;
        this.material = material;
    }

    //overloaded constructor
    public BottleRecord(boolean capOn, int id, String date, double weightKg) {
        super(id, date, weightKg);
        this.capOn = capOn;
        material = "Bottle";
    }
    
    //default constructor
    public BottleRecord() {
       material = "Bottle";
    }
    
    //set methods()
    public void setCap(boolean capOn) {
        this.capOn = capOn;
    }
    
    //get methods
    public boolean getCap() {
        return capOn;
    }

    //override method
    @Override
    public String getMaterial(){
        return material;
    }
    
    @Override
    public String printDetails() {
        return super.printDetails() + " | Type: " + material + " | CapOn: " + capOn ;
    }
}
