
package GUI;

import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JTabbedPane;

import ManagementClasses.*;
import java.awt.Window;
import java.sql.SQLException;
import javax.swing.SwingUtilities;

public class MainFrame_New extends JFrame {

    private static JTabbedPane tabbedPane;

    // Management Classes
    private BorrowerManagement borrowerManagement;
    private LoanAccountManagement loanAccountManagement;
    private PaymentsManagement paymentsManagement;
    
    //Panel (GUI) Classes
    private static DashboardPanel_New dashboardPanel;
    private static BorrowerAccountPanel_New borrowerAccountPanel;
    private static LoanAccountPanel_New loanAccountPanel;
    private static PaymentsPanel_New_New paymentsPanel;

    public MainFrame_New() {

        initializeManagementClasses();

        initializeFrame();
        initializeComponents();
        addComponents();
    }

    private void initializeManagementClasses() {

        borrowerManagement = new BorrowerManagement();
        loanAccountManagement = new LoanAccountManagement();
        paymentsManagement = new PaymentsManagement();
    }

    private void initializeFrame() {

        setTitle("Loaning Management System");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setSize(1366, 768);

        setMinimumSize(new Dimension(1024, 700));

        setLocationRelativeTo(null);
    }

    private void initializeComponents() {

        tabbedPane = new JTabbedPane();
    }

    private void addComponents() {

        try {
            
            dashboardPanel =  new DashboardPanel_New(borrowerManagement, loanAccountManagement, paymentsManagement);
            
            tabbedPane.addTab(
                "Dashboard",
                dashboardPanel
            );
            
            loanAccountPanel = new LoanAccountPanel_New();
            
            tabbedPane.addTab(
                "Loan Accounts",
                loanAccountPanel
            );
            
            borrowerAccountPanel = new BorrowerAccountPanel_New();
            
            tabbedPane.addTab(
                "Borrower Accounts",
                borrowerAccountPanel
            );
            
            paymentsPanel = new PaymentsPanel_New_New();
            
            tabbedPane.addTab(
                "Payment Transactions",
                paymentsPanel
            );
        } catch (SQLException e) {
            e.printStackTrace();
        }

        add(tabbedPane);
    }
    
    public static JTabbedPane getTabbedPane() {
        
        return tabbedPane;
    }
    
    public static BorrowerAccountPanel_New getBorrowerAccountPanel() {
    
        return borrowerAccountPanel;
    }
    
    public static LoanAccountPanel_New getLoanAccountPanel() {
    
        return loanAccountPanel;
    }
    
    public static PaymentsPanel_New_New getPaymentPanel() {
    
        return paymentsPanel;
    }
    
    public static DashboardPanel_New getDashboardPanel() {
    
        return dashboardPanel;
    }
    
}
