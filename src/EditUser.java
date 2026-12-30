import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class EditUser {
    private JPanel panel;
    private JPanel mainPanel;
    private JTextField txtName;
    private JComboBox cboSex;
    private JTextField txtEmail;
    private JTextField txtPwd;
    private JComboBox cboUserType;
    private JButton saveButton;
    private JButton cancelButton;
    private JButton clearButton;

    public EditUser(int uid,int recordid){
        JFrame frame= new JFrame("edit user");
        frame.setExtendedState(Frame.MAXIMIZED_BOTH);
        frame.setDefaultCloseOperation(WindowConstants.DO_NOTHING_ON_CLOSE);
        frame.add(mainPanel);
        frame.setVisible(true);

        String sql="select * from tblUser where userID="+recordid;
        try {
            Statement st=MyConnection.connection().createStatement();
            ResultSet rs=st.executeQuery(sql);
            while (rs.next()){
                txtEmail.setText(rs.getString("userEmail"));
                txtName.setText(rs.getString("userName"));
                txtPwd.setText(rs.getString("userPwd"));
                if(rs.getString("userSex").equals("Male")){
                    cboSex.setSelectedIndex(0);
                }else{
                    cboSex.setSelectedIndex(1);
                }
                if(rs.getString("userType").equals("Admin")){
                    cboUserType.setSelectedIndex(0);
                }else if(rs.getString("userType").equals("Sale")){
                    cboUserType.setSelectedIndex(1);
                }else{
                    cboUserType.setSelectedIndex(2);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


        cancelButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
              UserControl userControl= new UserControl(uid);
              frame.setVisible(false);
            }
        });
    }


}
