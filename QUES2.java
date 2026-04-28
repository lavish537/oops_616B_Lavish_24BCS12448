import java.sql.*;

public class QUES2 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/my_db";
        String user = "root";
        String password = "Lavish227";

        int studentId = 101;
        String newName = "Lavish";
        int newMarks = 90;

        String sql = "UPDATE students SET name = ?, marks = ? WHERE id = ?";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, user, password);
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, newName);
            ps.setInt(2, newMarks);
            ps.setInt(3, studentId);
            int rowsUpdated = ps.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("updated successfully");
            } else {
                System.out.println("try again");
            }
            ps.close();
            conn.close();

        } catch (Exception e) {
    e.printStackTrace();   // shows the actual error in CMD
}

    }
}
