package loanmanagementsystem;

import GUI.*;
import javax.swing.SwingUtilities;

public class LoanManagementSystem {
    
    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(() -> {
        
            MainFrame_New mainframe = new MainFrame_New();
            mainframe.setVisible(true);
        });
        
    }
    
}
