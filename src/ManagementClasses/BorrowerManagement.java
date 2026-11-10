package ManagementClasses;

import DomainClasses.BorrowerDetails;
import DataStorageClasses.*;
import GUI.*;

import java.util.HashMap;
import java.util.ArrayList;
import java.time.LocalDate;

public class BorrowerManagement {
    
    private static HashMap<Integer, BorrowerDetails> borrowersContainer;
    private static FileAccountRepository accountDeclarations;
    private static IdGenerator idGeneratorDeclaration;
    
    public BorrowerManagement() {
        borrowersContainer = new HashMap<>();
        accountDeclarations = new FileAccountRepository();
        idGeneratorDeclaration = new IdGenerator();
        
        borrowersContainer.putAll(accountDeclarations.loadBorrowers());
    }
    
    public String getBorrowerName_temp(int borrowerID) {
        BorrowerDetails borrower = borrowersContainer.get(borrowerID);
        
        return borrower.getBorrowerName();
    }
    public int getBorrowerAge_temp(int borrowerID) {
        BorrowerDetails borrower = borrowersContainer.get(borrowerID);
        
        return borrower.getBorrowerAge();
    }
    public char getBorrowerGender_temp(int borrowerID) {
        BorrowerDetails borrower = borrowersContainer.get(borrowerID);
        
        return borrower.getBorrowerGender();
    }
    public void saveBorrowerFile_temp() {
        accountDeclarations.saveBorrowers(borrowersContainer);
    }
    public String getBorrowerStatus(int borrowerID) {
        BorrowerDetails borrower = borrowersContainer.get(borrowerID);
        
        return borrower.getBorrowerStatus();
    }
    
    public int createBorrowerAccount( 
        String borrowerName_temp, 
        int borrowerAge_temp, 
        char borrowerGender_temp, 
        String borrowerAddress_temp, 
        String borrowerPhoneNo_temp,
        String borrowerEmailAddress_temp) {
        
        int borrowerID_temp = idGeneratorDeclaration.newIdGeneratorBorrower();      
        String borrowerStatus_temp = "Inactive";
        LocalDate borrowerDateOfCreation_temp = LocalDate.now();
        
        BorrowerDetails newBorrower = new BorrowerDetails(
            borrowerID_temp, 
            borrowerName_temp, 
            borrowerAge_temp, 
            borrowerGender_temp, 
            borrowerAddress_temp, 
            borrowerPhoneNo_temp,
            borrowerEmailAddress_temp,
            borrowerStatus_temp,
            borrowerDateOfCreation_temp);
        
        borrowersContainer.put(borrowerID_temp, newBorrower);
        
        return borrowerID_temp;
    }
    
    public BorrowerDetails getBorrowerByID(int borrowerID_temp) {
        if (borrowersContainer.containsKey(borrowerID_temp)) {
            return borrowersContainer.get(borrowerID_temp);
        }
        else return null;
    }
    
    public ArrayList<BorrowerDetails> getBorrowerByName(String borrowerName_temp) {
        ArrayList<BorrowerDetails> listOfBorrowers = new ArrayList<>();
        
        for (BorrowerDetails borrower : borrowersContainer.values()) {
            String borrowerName = borrower.getBorrowerName();
            
            if (borrowerName.equalsIgnoreCase(borrowerName_temp)) {
                listOfBorrowers.add(borrower);
            }
        }
        
        if (listOfBorrowers.isEmpty()) return null;
        else return listOfBorrowers;
    }
    
    public void updateBorrowerDetails(
        int borrowerID_temp,    
        String borrowerName_temp, 
        int borrowerAge_temp, 
        char borrowerGender_temp, 
        String borrowerAddress_temp, 
        String borrowerPhoneNo_temp,
        String borrowerEmailAddress_temp) {
    
        if (!borrowersContainer.containsKey(borrowerID_temp)) {
            // Notification Alert --- //
        }
        
        BorrowerDetails borrower = borrowersContainer.get(borrowerID_temp);
        
        borrower.setBorrowerName(borrowerName_temp);
        borrower.setBorrowerAge(borrowerAge_temp);
        borrower.setBorrowerGender(borrowerGender_temp);
        borrower.setBorrowerAddress(borrowerAddress_temp);
        borrower.setBorrowerPhoneNo(borrowerPhoneNo_temp);
        borrower.setBorrowerEmailAddress(borrowerEmailAddress_temp);
    }
    
    public void deleteBorrowerDetails(int borrowerID_temp) {
        if (!borrowersContainer.containsKey(borrowerID_temp)) {} {
            // Notification Alert --- //
        }
        
        BorrowerDetails borrower = borrowersContainer.get(borrowerID_temp);
        borrower = null;
        
        borrowersContainer.remove(borrowerID_temp);
    }

    public void changeBorrowerStatus(int borrowerID_temp, String newBorrowerStatus) {
        if (!borrowersContainer.containsKey(borrowerID_temp)) {} {
            // Notification Alert --- //
        }
        
        BorrowerDetails borrower = borrowersContainer.get(borrowerID_temp);
        borrower.setBorrowerStatus(newBorrowerStatus);
    }
    
    public HashMap<Integer, BorrowerDetails> getAllBorrowers() {
        
        return borrowersContainer;
    }
    
    public static ArrayList<String> getBorrowerID_Name() {
    
        ArrayList<String> borrowers = new ArrayList<>();
        
        for (BorrowerDetails borrower : borrowersContainer.values()) {
        
            String borrowerID = String.valueOf(borrower.getBorrowerID());
            String borrowerName = borrower.getBorrowerName();
            
            borrowers.add(borrowerID + " - " + borrowerName);
        }
        
        return borrowers;
    }
    
}
