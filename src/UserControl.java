import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class UserControl {
    private JPanel mainPanel;
    private JButton addNewButton;
    private JButton editButton;
    private JButton deleteButton;
    private JButton searchButton;
    private JButton backButton;
    private JTable table1;
    private JTextField txtSearch;
    private int recordeID=0;

    public UserControl(int userID){
        JFrame frame=new JFrame("User Control");
        frame.setExtendedState(Frame.MAXIMIZED_BOTH);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.add(mainPanel);
        String sql="select * from tblUser";
        User.setUserToTable(table1,sql);

        frame.setVisible(true);
        backButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                AdminDashboard admin= new AdminDashboard();
                frame.setVisible(false);
            }
        });
        addNewButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                AddNewUser newUser=new  AddNewUser(userID);
                frame.setVisible(false);
            }
        });
        table1.addMouseListener(new MouseAdapter() {
        });
        table1.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                recordeID=Integer.parseInt(
                        table1.getValueAt(table1.getSelectedRow(),0)+"");
                System.out.println(recordeID);
            }
        });
        deleteButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int result=User.deleteUser(recordeID);
                if(result>0){
                    JOptionPane.showMessageDialog(frame,"one record deleted!");
                    User.setUserToTable(table1,"select * from tblUser");
                }
            }
        });
        txtSearch.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String sql="select top 10 * from tbluser where userid like'%" + txtSearch.getText()+"%'  " +
                        " OR userName like'%"+txtSearch.getText()+"%' " +
                        " Or userEmail like'%"+txtSearch.getText()+"%' " +
                        " OR userType like'%"+txtSearch.getText()+"%'";
                User.setUserToTable(table1,sql);
            }
        });
        editButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                EditUser editUser= new EditUser(userID,recordeID);
                frame.setVisible(false);
            }
        });
    }
}
