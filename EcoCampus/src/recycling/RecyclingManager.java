/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recycling;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author Shan Narayanan
 */
public class RecyclingManager implements Serializable{
    //declaring variables
    private ArrayList<RecyclingRecord> records;
    private double totalWeight; 

    //defalut constructor
    public RecyclingManager() {
        records = new ArrayList<>();
        
    }
    
    //adding records
    public void addRecord(RecyclingRecord record){
        if(record != null){
            int id = 0;
            for(RecyclingRecord r :  records){
                if(r.getId() > id){
                    id = r.getId();
                }
            }
            record.setId(id + 1);
            records.add(record);
        }else{
            System.out.println("Error!! you have'nt entered anything");
        }
    }
    
    //getting records
    public ArrayList<RecyclingRecord> getRecords(){
        return records;
    }
    
    //searching by material
    public ArrayList<RecyclingRecord> searchByMaterial(String material){
        ArrayList<RecyclingRecord> temp = new ArrayList<>();
        for(RecyclingRecord r : records){
            if(r.getMaterial().equalsIgnoreCase(material)){
                temp.add(r);
            }
        }
        return temp;
    }
    
    //searching by id
    public ArrayList<RecyclingRecord> searchById(int id){
        ArrayList<RecyclingRecord> temp = new ArrayList<>();
        for(RecyclingRecord r : records){
            if(r.getId() == id){
                temp.add(r);
            }
        }
        return temp;
    }
    
    //gettting total points
    public double getTotalPoints(){
        double total = 0;
        for(RecyclingRecord r : records){
            total += r.computePoints();
        }
        return total;
    }
    
    //getting total number of entries
    public int getCount(){
        return records.size();
    }
    
    //deleting from records with id
    public void deleteRecord(int id){
        int count = 0;
        for(RecyclingRecord r : records){
            if(r.getId() == id){
                records.remove(r);
                JOptionPane.showMessageDialog(null, "You have succesfully deleted that record!");
                count += 1;
                break;
            }
        }
        if(count == 0){
            JOptionPane.showMessageDialog(null, "There is no such record that exists!");
        }
    }

    //writting to file
    public void writeToFile(){
       File outFile;
       FileOutputStream fStream;
       ObjectOutputStream oStream;
       
       try{
           outFile = new File("output.dat");
           fStream = new FileOutputStream(outFile);
           oStream = new ObjectOutputStream(fStream);
           
           oStream.writeObject(records);
           
           oStream.close();
       }catch(IOException e){
           System.out.println("Errror!!");
       }
    }
    
    //reading from file
    public void readFromFile(){
        File inFile;
        FileInputStream fStream;
        ObjectInputStream oStream;
        
        try{   
            inFile = new File("output.dat");
            fStream = new FileInputStream(inFile);
            oStream = new ObjectInputStream(fStream);
            records = (ArrayList<RecyclingRecord>) oStream.readObject();
            
            oStream.close();
        }catch(IOException e){
            System.out.println("Please add a record");
        }catch(ClassNotFoundException e){
            System.out.println("Error" + e);
        }
        
    }
    
    //getting total weight
    public double getTotalWeight(){ 
        for(RecyclingRecord r : records){
            totalWeight += r.getWeightKg();
        }
        return totalWeight;
    }
}