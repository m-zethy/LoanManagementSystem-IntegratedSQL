package ManagementClasses;

import DomainClasses.BorrowerDetails;
import DataStorageClasses.*;

import java.sql.SQLException;
import java.util.HashMap;
import java.time.LocalDate;

public class BorrowerManagement {
    
    private static BorrowerDataManagement borrowerDataManagement;
    
    public BorrowerManagement() {
        
        borrowerDataManagement = new BorrowerDataManagement();
    }
    
    public String getBorrowerName_temp(int borrowerID) throws SQLException {
        
        BorrowerDetails borrower = borrowerDataManagement.getBorrower(borrowerID);
        
        return borrower.getBorrowerName();
    }
    
    public LocalDate getBorrowerAge_temp(int borrowerID) throws SQLException {
        
        BorrowerDetails borrower = borrowerDataManagement.getBorrower(borrowerID);
        
        return borrower.getBorrowerBirthday();
    }
    
    public char getBorrowerGender_temp(int borrowerID) throws SQLException {
        
        BorrowerDetails borrower = borrowerDataManagement.getBorrower(borrowerID);
        
        return borrower.getBorrowerGender();
    }
    
    public String getBorrowerStatus(int borrowerID) throws SQLException {
        
        BorrowerDetails borrower = borrowerDataManagement.getBorrower(borrowerID);
        
        return borrower.getBorrowerStatus();
    }
    
    public int createBorrowerAccount( 
        String borrowerName_temp, 
        LocalDate borrowerBirthday_temp, 
        char borrowerGender_temp, 
        String borrowerAddress_temp, 
        String borrowerPhoneNo_temp,
        String borrowerEmailAddress_temp) throws SQLException {
        
        int borrowerID_temp = borrowerDataManagement.insertBorrower(
                borrowerName_temp,
                borrowerBirthday_temp, 
                borrowerGender_temp, 
                borrowerAddress_temp, 
                borrowerPhoneNo_temp, 
                borrowerEmailAddress_temp);
        
        return borrowerID_temp;
    }
    
    public BorrowerDetails getBorrowerByID(int borrowerID_temp) throws SQLException {
        
        return borrowerDataManagement.getBorrower(borrowerID_temp);
    }
    
    public void deleteBorrowerDetails(int borrowerID_temp) throws SQLException {
        
        borrowerDataManagement.deleteBorrower(borrowerID_temp);
    }

    public void changeBorrowerStatus(int borrowerID_temp, String newBorrowerStatus) throws SQLException {
        
        borrowerDataManagement.updateBorrowerStatus(borrowerID_temp, newBorrowerStatus, "System");
    }
    
    public HashMap<Integer, BorrowerDetails> getAllBorrowers() throws SQLException {
        
        return borrowerDataManagement.getBorrowersDatabase();
    }
    
}
