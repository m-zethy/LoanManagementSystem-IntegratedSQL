
package DomainClasses;

import java.time.LocalDate;
import java.io.Serializable;
import java.time.LocalDateTime;

public class BorrowerDetails implements Serializable {

    // Matches the serialVersionUID of your original class
    private static final long serialVersionUID = 3082916887681801642L;

    private int borrowerID = 0;
    private String borrowerName = "";
    private LocalDate borrowerBirthday;
    private char borrowerGender = ' ';
    private String borrowerAddress = "";
    private String borrowerPhoneNo = "";
    private String borrowerEmailAddress = "";
    private String borrowerStatus = "";
    private LocalDateTime borrowerDateOfCreation;
    private LocalDateTime borrowerLatestUpdate;

    public BorrowerDetails(
        int borrowerID_temp,
        String borrowerName_temp,
        LocalDate borrowerAge_temp,
        char borrowerGender_temp,
        String borrowerAddress_temp,
        String borrowerPhoneNo_temp,
        String borrowerEmailAddress_temp,
        String borrowerStatus_temp,
        LocalDateTime borrowerDateOfCreation_temp,
        LocalDateTime borrowerLatestUpdate_temp) {

        borrowerID = borrowerID_temp;
        borrowerName = borrowerName_temp.trim();
        borrowerBirthday = borrowerAge_temp;
        borrowerGender = Character.toUpperCase(borrowerGender_temp);
        borrowerAddress = borrowerAddress_temp.trim();
        borrowerPhoneNo = borrowerPhoneNo_temp.trim();
        borrowerEmailAddress = borrowerEmailAddress_temp.trim();
        borrowerStatus = borrowerStatus_temp.trim();
        borrowerDateOfCreation = borrowerDateOfCreation_temp;
        borrowerLatestUpdate = borrowerLatestUpdate_temp;
    }

    // Getters

    public int getBorrowerID() {
        return borrowerID;
    }

    public String getBorrowerName() {
        return borrowerName;
    }

    public LocalDate getBorrowerBirthday() {
        return borrowerBirthday;
    }

    public char getBorrowerGender() {
        return borrowerGender;
    }

    public String getBorrowerAddress() {
        return borrowerAddress;
    }

    public String getBorrowerPhoneNo() {
        return borrowerPhoneNo;
    }

    public String getBorrowerEmailAddress() {
        return borrowerEmailAddress;
    }

    public String getBorrowerStatus() {
        return borrowerStatus;
    }

    public LocalDateTime getBorrowerDateOfCreation() {
        return borrowerDateOfCreation;
    }
    
    public LocalDateTime getBorrowerLatestUpdate() {
        return  borrowerLatestUpdate;
    }

    // Setters with validation

    public void setBorrowerName(String newBorrowerName) {
        borrowerName = newBorrowerName.trim();
    }

    public void setBorrowerBirthday(LocalDate newBorrowerAge) {
        borrowerBirthday = newBorrowerAge;
    }

    public void setBorrowerGender(char newBorrowerGender) {
        borrowerGender = Character.toUpperCase(newBorrowerGender);
    }

    public void setBorrowerAddress(String newBorrowerAddress) {
        borrowerAddress = newBorrowerAddress.trim();
    }

    public void setBorrowerPhoneNo(String newBorrowerPhoneNo) {
        borrowerPhoneNo = newBorrowerPhoneNo.trim();
    }

    public void setBorrowerEmailAddress(String newBorrowerEmailAddress) {
        borrowerEmailAddress = newBorrowerEmailAddress.trim();
    }

    public void setBorrowerStatus(String newBorrowerStatus) {
        borrowerStatus = newBorrowerStatus.trim();
    }
    
    public void setBorrowerDateOfCreation(LocalDateTime newBorrowerDateOfCreation) {
        borrowerDateOfCreation = newBorrowerDateOfCreation;
    }
    
    public void setBorrowerLatestUpdate(LocalDateTime newBorrowerLatestUpdate) {
        borrowerLatestUpdate = newBorrowerLatestUpdate;
    }
}
