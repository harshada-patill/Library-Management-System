
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MemberDAO {

    public void addMember(String name, String email, String phone) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO Members (member_name, email, phone) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, phone);

            ps.executeUpdate();

            System.out.println("Member Added Successfully!");
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewMembers() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM Members";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- MEMBER LIST ---");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("member_id") + " | " +
                    rs.getString("member_name") + " | " +
                    rs.getString("email") + " | " +
                    rs.getString("phone")
                );
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
