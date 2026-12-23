import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class AddNewUser {
    private JPanel mainPanel;
    private JTextField txtName;
    private JComboBox cboSex;
    private JTextField txtEmail;
    private JTextField txtPwd;
    private JComboBox cboUserType;
    private JButton saveButton;
    private JButton cancelButton;
    private JButton clearButton;

    public AddNewUser(int uid){
        JFrame frame= new JFrame("Register New User");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setExtendedState(Frame.MAXIMIZED_BOTH);
        frame.add(mainPanel);
        frame.setVisible(true);
        cancelButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                UserControl userControl= new UserControl(uid);
                frame.setVisible(false);
            }
        });
        saveButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if(txtName.getText().equals("")){
                    txtName.setText("invalid name");
                    txtName.setToolTipText("invalid name");
                }else if(txtEmail.getText().equals("")){
                   txtEmail.setText("invalid email");
                }else if(txtPwd.getText().equals("")){
                    txtPwd.setText("invalid password");
                }else{
                    int result=User.registerNewUser(txtName.getText(),
                            cboSex.getSelectedItem().toString(),
                            txtEmail.getText(),
                            txtPwd.getText(),
                            cboUserType.getSelectedItem().toString());
                    if(result>0){
                        JOptionPane.showMessageDialog(saveButton,
                                "one record saved!");
                        UserControl userControl=new UserControl(uid);
                        frame.dispose();
                    }
                }
            }
        });
    }


}
