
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
        
            tabbedPane.addTab(
                "Dashboard",
                new DashboardPanel_New(
                    borrowerManagement,
                    loanAccountManagement,
                    paymentsManagement
                )
            );

            tabbedPane.addTab(
                "Loan Accounts",
                new LoanAccountPanel_New()
            );

            tabbedPane.addTab(
                "Borrower Accounts",
                new BorrowerAccountPanel_New()
            );

            tabbedPane.addTab(
                "Payment Transactions",
                new PaymentsPanel_New_New()
            );
        } catch (SQLException e) {
            e.printStackTrace();
        }

        add(tabbedPane);
    }
    
    public static JTabbedPane getTabbedPane() {
        
        return tabbedPane;
    }
    
}
