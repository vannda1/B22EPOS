import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class User {

    public static int deleteUser(int id){
        String sql="delete from tbluser where userid="+id;
        try {
            PreparedStatement ps=MyConnection.connection().prepareStatement(sql);
            int result= ps.executeUpdate();
            return result;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }
    public static int registerNewUser(String...user){
        String sql="insert into tblUser(userName,userSex,userEmail,userPwd," +
                "userType) values(?,?,?,?,?)";
        try {
            PreparedStatement ps=MyConnection.connection().prepareStatement(sql);
            ps.setString(1,user[0]);
            ps.setString(2,user[1]);
            ps.setString(3,user[2]);
            ps.setString(4,user[3]);
            ps.setString(5,user[4]);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public static void setUserToTable(JTable tbl,String sql){
        ResultSet rs=getUser(sql);
        ResultSet rs1=getUser(sql);
        int rowCount=0;
        while (true){
            try {
                if (!rs1.next()) break;
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            rowCount++;
        }
        String colName[]={"user ID","user name","sex","email"};
        String data[][]= new String[rowCount][colName.length];
        int idx=0;
        while (true){
            try {
                if (!rs.next()) break;
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            try {
                data[idx][0]=rs.getInt("userID")+"";
                data[idx][1]=rs.getString("userName");
                data[idx][2]=rs.getString("userSex");
                data[idx][3]=rs.getString("userEmail");
                idx++;
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        DefaultTableModel model= new DefaultTableModel(data,colName);
        tbl.setModel(model);
    }




    public static ResultSet getUser(String sql){
        ResultSet rs;
        try {
            Statement st=MyConnection.connection().createStatement();
            rs=st.executeQuery(sql);
            return rs;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
