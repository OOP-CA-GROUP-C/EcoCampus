/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package surplus_Utkarsh_Mishra;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Iterator;

/**
 *
 * @author UtkarshMishra
 */
public class SurplusManager implements SurplusOperations {
    
    private static SurplusManager instance;

    private ArrayList<SurplusItem> listings;
    private SurplusFileHandler fileHandler;
    private int nextId;
    
    // Private constructor 
    private SurplusManager() {
        listings = new ArrayList<>();
        fileHandler = new SurplusFileHandler();
        nextId = 1;
        loadFromFile();
    }
    
    //checking if an instance already exists , if not it creates one
    public static SurplusManager getInstance() {
        if (instance == null) {
            instance = new SurplusManager();
        }
        return instance;
    }
    
    
    //override methods
    
    //to add a listing and set the id
    @Override
    public void addListing(SurplusItem item) {
        if (item != null) {
            item.setId(nextId);
            nextId++;
            listings.add(item);
            saveToFile();
        }
    }

    @Override
    public ArrayList<SurplusItem> getAllListings() {
        return listings;
    }
    
    //to see just the listings marked as available
    @Override
    public ArrayList<SurplusItem> getAvailableListings() {
        ArrayList<SurplusItem> available = new ArrayList<>();
        for (SurplusItem item : listings) {
            if (item.getStatus() != null && item.getStatus().equalsIgnoreCase("Available")) {
                available.add(item);
            }
        }
        return available;
    }
    
    //to search by category
    @Override
    public ArrayList<SurplusItem> searchByCategory(String category) {
        if (category == null || category.trim().isEmpty() || category.equalsIgnoreCase("All")) {
            return getAllListings();
        }

        ArrayList<SurplusItem> results = new ArrayList<>();
        for (SurplusItem item : listings) {
            if (item.getCategory() != null && item.getCategory().equalsIgnoreCase(category.trim())) {
                results.add(item);
            }
        }
        return results;
    }
    
    //to claim listing and also check if it is already 
    @Override
    public boolean claimListing(int id) {
        for (SurplusItem item : listings) {
            if (item.getId() == id) {
                if (item.getStatus().equalsIgnoreCase("Available")) {
                    item.setStatus("Claimed");
                    saveToFile();
                    return true;
                }
                return false;
            }
        }
        return false;
    }
    
    @Override
    public int deleteExpiredListings() {
        int removedCount = 0;
        Iterator<SurplusItem> it = listings.iterator();

        while (it.hasNext()) {
            SurplusItem current = it.next();
            boolean markedExpired = current.getStatus().equalsIgnoreCase("Expired");
            boolean pastDeadline = current.getStatus().equalsIgnoreCase("Available") && isDeadlinePassed(current.getPickupDeadline());
            if (markedExpired || pastDeadline) {
                it.remove(); //removes the listings
                removedCount++;
            }
        }

        if (removedCount > 0) {
            saveToFile();
        }
        return removedCount;
    }
    
    @Override
    public boolean deleteListingById(int id) {
        Iterator<SurplusItem> it = listings.iterator();
        while (it.hasNext()) {
            SurplusItem current = it.next();
            if (current.getId() == id) {
                it.remove();
                saveToFile();
                return true;
            }
        }
        return false;
    }

    @Override
    public void saveToFile() {
        fileHandler.saveItems(listings);
    }

    @Override
    public void loadFromFile() {
        listings = fileHandler.loadItems();

        // Ensure nextId is always higher than any previous loaded ID to prevent duplicates
        int maxId = 0;
        for (SurplusItem item : listings) {
            if (item.getId() > maxId) {
                maxId = item.getId();
            }
        }
        nextId = maxId + 1;
    }
    
    public SurplusItem findListingById(int id) {
        for (SurplusItem item : listings) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }
    
    //used to get values for the dashboard
    public SurplusStats getDashboardStats() {
        int activeCount = 0;
        int claimedCount = 0;
        double totalMoneySaved = 0.0;
        double totalWastePrevented = 0.0;

        for (SurplusItem item : listings) {
            if (item.getStatus().equalsIgnoreCase("Available")) {
                activeCount++;
            } else if (item.getStatus().equalsIgnoreCase("Claimed")) {
                claimedCount++;
                totalMoneySaved += item.calculateMoneySaved();
                totalWastePrevented += item.calculateWastePreventedKg();
            }
        }

        return new SurplusStats(activeCount, claimedCount, totalMoneySaved, totalWastePrevented);
    }
    
    private boolean isDeadlinePassed(String deadline) {
        if (deadline == null || deadline.trim().isEmpty()) {
            return false;
        }
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("H:mm"); //used to format the time to check for expired
            LocalTime deadlineTime = LocalTime.parse(deadline.trim(), formatter);
            return deadlineTime.isBefore(LocalTime.now());
        } catch (DateTimeParseException e) {
            return false;
        }
    }
    
}
