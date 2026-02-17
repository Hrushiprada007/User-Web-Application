package in.hrushiit.dao;

import java.sql.*;
import java.sql.Date;
import java.util.*;
import in.hrushiit.dto.UserDTO;
import in.hrushiit.util.ConnectionFactory;

public class userDAO {

    private static final String INSERT_SQL =
        "INSERT INTO user_dtls(user_name,user_email,user_password,user_phoneno,user_dob) VALUES(?,?,?,?,?)";

    private static final String SELECT_SQL =
        "SELECT * FROM user_dtls";

    // SAVE USER
    public boolean saveUser(UserDTO dto) {
        boolean flag = false;
        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_SQL)) {

            ps.setString(1, dto.getUserName());
            ps.setString(2, dto.getUserEmail());
            ps.setString(3, dto.getUserPassword());
            ps.setString(4, dto.getUserPhoneno());
            ps.setDate(5, Date.valueOf(dto.getUserDob()));

            flag = ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return flag;
    }

    // GET ALL USERS
    public List<UserDTO> getUsers() {
        List<UserDTO> users = new ArrayList<>();

        try (Connection con = ConnectionFactory.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(SELECT_SQL)) {

            while (rs.next()) {
                UserDTO user = new UserDTO();
                user.setUserId(rs.getInt("user_id"));
                user.setUserName(rs.getString("user_name"));
                user.setUserEmail(rs.getString("user_email"));
                user.setUserPassword(rs.getString("user_password"));
                user.setUserPhoneno(rs.getString("user_phoneno"));
                user.setUserDob(rs.getDate("user_dob").toLocalDate());
                users.add(user);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return users;
    }

    // DELETE USER
    public boolean deleteUser(int id) {
        boolean flag = false;
        String sql = "DELETE FROM user_dtls WHERE user_id=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            flag = ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return flag;
    }

    // GET USER BY ID
    public UserDTO getUserById(int id) {
        UserDTO user = null;
        String sql = "SELECT * FROM user_dtls WHERE user_id=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                user = new UserDTO();
                user.setUserId(rs.getInt("user_id"));
                user.setUserName(rs.getString("user_name"));
                user.setUserEmail(rs.getString("user_email"));
                user.setUserPassword(rs.getString("user_password"));
                user.setUserPhoneno(rs.getString("user_phoneno"));
                user.setUserDob(rs.getDate("user_dob").toLocalDate());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return user;
    
    }

    // UPDATE USER
    public boolean updateUser(UserDTO user) {
        boolean flag = false;

        String sql = """
            UPDATE user_dtls
            SET user_name=?,
                user_email=?,
                user_password=?,
                user_phoneno=?,
                user_dob=?
            WHERE user_id=?
            """;

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user.getUserName());
            ps.setString(2, user.getUserEmail());
            ps.setString(3, user.getUserPassword());
            ps.setString(4, user.getUserPhoneno());
            ps.setDate(5, java.sql.Date.valueOf(user.getUserDob()));
            ps.setInt(6, user.getUserId());

            flag = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return flag;
    }
}