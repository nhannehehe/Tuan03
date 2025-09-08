package iuh.fit.se.tuan03.Bai02.dao;


import iuh.fit.se.tuan03.Bai02.model.Student;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    private String jdbcURL = "jdbc:mysql://localhost:3306/studentdb?useSSL=false&serverTimezone=UTC";
    private String jdbcUsername = "root";
    private String jdbcPassword = "root";

    private static final String SELECT_ALL_STUDENTS = "SELECT * FROM student";

    protected Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
            System.out.println("Kết nối MySQL thành công!");
        } catch (SQLException e) {
            System.out.println("Lỗi kết nối MySQL: " + e.getMessage());
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            System.out.println("Lỗi driver: " + e.getMessage());
            e.printStackTrace();
        }
        return connection;
    }

    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        try (Connection connection = getConnection();
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(SELECT_ALL_STUDENTS)) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String firstName = rs.getString("firstName");
                String lastName = rs.getString("lastName");
                String email = rs.getString("email");
                String mobileNumber = rs.getString("mobileNumber");
                students.add(new Student(id, firstName, lastName, email, mobileNumber));
            }
            System.out.println("Tìm thấy " + students.size() + " sinh viên."); // Log số lượng
        } catch (SQLException e) {
            System.out.println("Lỗi truy vấn: " + e.getMessage());
            e.printStackTrace();
        }
        return students;
    }
    public void addStudent(Student student) throws SQLException {
        String sql = "INSERT INTO student (firstName, lastName, email, mobileNumber) VALUES (?, ?, ?, ?)";
        try (Connection connection = getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, student.getFirstName());
            pstmt.setString(2, student.getLastName());
            pstmt.setString(3, student.getEmail());
            pstmt.setString(4, student.getMobileNumber());
            pstmt.executeUpdate();
            System.out.println("Thêm sinh viên thành công: " + student.getFirstName());
        }
    }
}