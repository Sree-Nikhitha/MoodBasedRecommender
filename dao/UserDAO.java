package dao;

import java.sql.*;
import model.User;
import util.DBConnection;

public class UserDAO {

    public void add(User u) {

        try {
            Connection con = DBConnection.getConnection();

            String q = "insert into users(name, mood, time_available, suggestion) values(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(q);

            ps.setString(1, u.getName());
            ps.setString(2, u.getMood());
            ps.setInt(3, u.getTime());
            ps.setString(4, u.getSuggestion());

            ps.executeUpdate();

            System.out.println("Data saved");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void viewAll() {

        try {
            Connection con = DBConnection.getConnection();

            String q = "select * from users";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(q);

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " " +
                    rs.getString("name") + " " +
                    rs.getString("mood") + " " +
                    rs.getString("suggestion")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}