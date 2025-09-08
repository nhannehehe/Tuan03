package iuh.fit.se.tuan03.Bai02.controller;



import iuh.fit.se.tuan03.Bai02.dao.StudentDAO;
import iuh.fit.se.tuan03.Bai02.model.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/AddStudentServlet")
public class AddStudentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Lấy tham số từ form
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String email = request.getParameter("email");
        String mobileNumber = request.getParameter("mobileNumber");

        // Tạo đối tượng sinh viên (ID tự tăng trong database)
        Student student = new Student(0, firstName, lastName, email, mobileNumber); // ID 0, database tự tăng
        StudentDAO dao = new StudentDAO();

        try {
            dao.addStudent(student); // Thêm phương thức addStudent
            response.sendRedirect("add-student.jsp?success=true");
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Error adding student: " + e.getMessage());
            request.getRequestDispatcher("add-student.jsp").forward(request, response);
        }
    }
}