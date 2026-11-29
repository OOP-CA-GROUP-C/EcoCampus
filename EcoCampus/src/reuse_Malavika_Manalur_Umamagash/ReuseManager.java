/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reuse_Malavika_Manalur_Umamagash;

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
 * @author malavikaumamagash
 */
public class ReuseManager implements Serializable {

    //declaring ArrayList
    private static ArrayList<ReuseItem> items = new ArrayList<>();
    private static int id = 1;

    // creating a arraylist
    public ReuseManager() {

    }

    //add item:
    //ReuseItem item is a runtime polymorphism as ResueItem is the parent class and remaining classes are inheriting from them
    public static void addItem(ReuseItem item) {
        
        //setting id so item can be deleted and displayed by refering to that id
        item.setId(id);
        id++;
        items.add(item);//item can be book tb(textbook) novel,clothes,jacket or even fw which is being added to the arraylist
        writeFile();

        System.out.println("Added: " + item.getTitle() + " | total = " + items.size());

    }

    //search item:
    public static ArrayList<ReuseItem> searchItem(String category) {
        //new arrayList search is created 
        ArrayList<ReuseItem> search = new ArrayList<>();
        //checking the category for none selected and validationg 
        if (category.equals("None selected")) {
            JOptionPane.showMessageDialog(null, "Please select a category for searching");
            return search;
        }
        //using for each loop for every reuse in items arraylist and then adding the object to the arraylist 
        for (ReuseItem reuse : items) {            
            if(reuse.getCategory().equals(category)){
                search.add(reuse);
            }

        }

        return search;
    }

    //delete item:
    //deleting item by getting their id from ItemListForm gui and checking if it matches if yes then deleting 
    public static void deleteItems(int delete) {
        //using for loop
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == delete) {
                items.remove(i);
                writeFile();
                JOptionPane.showMessageDialog(null, " Item Deleted successfully ");
                return;
            }
        }
        
        JOptionPane.showMessageDialog(null,"Item Not found");
        
    }

    //display item:
    public static String displayItems(){
        //checking for empty values 
        if (items.equals("")){
            return "no item found";
        }

        String display = "";

        for(ReuseItem item : items){
            display =display+" ID: " + item.getId() + " | Title: " + item.getTitle() + " | Condition: " + item.getCondition() + " |Details: " + item.getDetails() + "\n";
        }
        return display;
    }
    
    //claim item:
    public static String claimedBy(int claimId,String name){
        //for loop through items arraylist
        for(ReuseItem item:items){
            if (item.getId() == claimId){
                //checking the getStatus method if yes then the user can claim 
                if(item.getStatus().equals("Available")){
                    item.setAvailable(false);
                    writeFile();
                    return "Successsfully the item is claimed by " + name + " Please contact the owner to pick this item " + item.getContact();
                }else{
                    return "The item is already claimed sorry!";
                }
            }
        }
        return "The item could not be found please try again";
    }
    
    
    //statistic summary form
    //getting the total number of items 
    public static String getTotalItems(){
        //so for this i just used .size() method to get the total
        return "Total Items: "+items.size();
        
    }
    //getting the total number of claimed items
    public static String getTotalClaimedItems(){
        //counting the total number of not available from getStatus method
        int count = 0;
        for(ReuseItem item:items){
            if(item.getStatus().equals("Not Available")){
                count++;
            }
        }
        return "Claimed Items: "+count;
    }
    //getting the total number of not claimed items
    public static String getTotalNotClaimedItems(){
        //counting the total number of available items from the getStatus method
        int count = 0;
        for(ReuseItem item:items){
            if(item.getStatus().equals("Available")){
                count++;
            }
        }
        return "Not Claimed Items: "+count;
    }
    //getting the total number of items in a particular category
    public static String getTotalCategoryItems() {
        //storing all the category in a list
        String categories[] = {"Books", "Textbooks", "Novels", "Clothes", "Jackets", "Footwears"};
        String result = "";
        //this loop runs along the list
        for (String category : categories) {
            int count = 0;
            //this list runs along the arraylist 
            for (ReuseItem item : items) {
                if (item.getCategory().equals(category)) {
                    count++;
                }
            }
            result = result+"Total Items in "+category + ":  " + count + " \n";
        }
        return result;    
    }
        
    
    //file handling
    public static void writeFile() {
        //declaring the file output objects
        File outFile;
        FileOutputStream outStream;
        ObjectOutputStream outObj;

        try{
            //creating the file output objects 
            outFile = new File("reuse.dat");
            outStream = new FileOutputStream(outFile);
            outObj = new ObjectOutputStream(outStream);

            outObj.writeObject(items);
            outObj.close();

        }catch (IOException e) {            
            JOptionPane.showMessageDialog(null, e);

        }
        

    }
    //own method for mail validation 
    public static boolean isContactValid(String contact){
        
        //I used indexOf to know which index is @ located
        int atIndex = contact.indexOf('@');
        //lastIndexOf is to know which index is . appearing last
        int dotIndex = contact.lastIndexOf('.');
        
        if(atIndex < 1){
            //returning false because @ cannot be a first word in a valid email id
            return false; 
        }
        
        if(dotIndex < atIndex + 2){
            //returning false because either there is no dot before @ or there nothing between @ and dot
            return false;
        }
        
        if(dotIndex == contact.length()-1){
            //returning false because . cannot be the last character
            return false;
        }
        
        return true; //all condition satisfied 
        
    }
    
    public static void readFile(){
        
        File inputFile;
        FileInputStream inputStream;
        ObjectInputStream inputObj;
        //file name is reuse.dat
        inputFile = new File("reuse.dat");
        if(!inputFile.exists()){
            return;
        }
        
        try{
            
            inputStream = new FileInputStream(inputFile);
            inputObj = new ObjectInputStream(inputStream);
            
            items = (ArrayList<ReuseItem>) inputObj.readObject();
            inputObj.close();
            
            //the id continues
            for (ReuseItem item : items) {
                if (item.getId() >= id) {
                    id = item.getId() + 1;
                }
            }
        //Input output exception    
        }catch (IOException  e){
            JOptionPane.showMessageDialog(null,e);
        //class not found exception    
        }catch(ClassNotFoundException e){
            JOptionPane.showMessageDialog(null, e);
        }
        
        
        
                
        
        
        
    }
        
        

}
