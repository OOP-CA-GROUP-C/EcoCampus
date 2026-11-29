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
public class CanRecord extends RecyclingRecord implements Serializable, RecyclingOperations{
    //declare variables
    private double pointsPerKg, points;
    private String material;
    private boolean crushed;
    
    //default constructor
    public CanRecord() {
       pointsPerKg = 5.0;
       material = "Can";
    }
    
    //overloaded constructor
    public CanRecord(boolean crushed, int id, String date, double weightKg) {
        super(id, date, weightKg);
        this.crushed = crushed;
        pointsPerKg = 5.0;
        points = 0.0;
        material = "Can";
    }

    //full constructor
    public CanRecord(double pointsPerKg, double points, String material, boolean crushed, int id, String date, double weightKg) {
        super(id, date, weightKg);
        this.pointsPerKg = pointsPerKg;
        this.points = points;
        this.material = material;
        this.crushed = crushed;
    }

    //set method
    public void setCrushed(boolean crushed) {
        this.crushed = crushed;
    }
    
    //get method
    public boolean getCrushed() {
        return crushed;
    }

    //override methods
    @Override
    public String getMaterial() {
        return material;
    }

    @Override
    public double computePoints() {
        if(crushed){
            points = (pointsPerKg * weightKg) + 2;
        }else{
            points = pointsPerKg * weightKg;
        }
        return points;
    }

    @Override
    public String printDetails() {
        return super.printDetails() + " | Material: " + material + " | Points: " + points + " | Crushed: " + crushed;
    }
    
}
