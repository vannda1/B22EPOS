import javax.swing.*;
import java.awt.*;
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
    }
}
