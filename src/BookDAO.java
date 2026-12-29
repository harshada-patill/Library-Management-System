
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BookDAO {

    public void addBook(String name, String author, int quantity) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO Books (book_name, author, quantity, available) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, author);
            ps.setInt(3, quantity);
            ps.setInt(4, quantity);

            ps.executeUpdate();

            System.out.println("Book Added Successfully!");
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewBooks() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM Books";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- BOOK LIST ---");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("book_id") + " | " +
                    rs.getString("book_name") + " | " +
                    rs.getString("author") + " | " +
                    rs.getInt("available")
                );
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

public void issueBook(int bookId) {
    try {
        Connection con = DBConnection.getConnection();

        String sql = "UPDATE Books SET available = available - 1 WHERE book_id = ? AND available > 0";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, bookId);

        int result = ps.executeUpdate();

        if (result > 0) {
            System.out.println("Book Issued Successfully!");
        } else {
            System.out.println("Book Not Available!");
        }

        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}

public void returnBook(int bookId) {
    try {
        Connection con = DBConnection.getConnection();

        String sql = "UPDATE Books SET available = available + 1 WHERE book_id = ? AND available < quantity";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, bookId);

        int result = ps.executeUpdate();

        if (result > 0) {
            System.out.println("Book Returned Successfully!");
        } else {
            System.out.println("Invalid Book ID!");
        }

        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}

}
