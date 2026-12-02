import javax.swing.*;
import java.awt.*;

public class TestUserControl {
    private JButton backButton;
    private JButton addNewButton;
    private JButton editButton;
    private JButton deleteButton;
    private JButton button5;
    private JTable table1;
    private JPanel mainPanel;

    public TestUserControl(){
        JFrame frame= new JFrame();
        frame.setExtendedState(Frame.MAXIMIZED_BOTH);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.add(mainPanel);
        User.setUserToTable(table1,"select * from tbluser");


        frame.setVisible(true);
    }

    public static void main(String[] args) {
        TestUserControl control= new TestUserControl();
    }
}
