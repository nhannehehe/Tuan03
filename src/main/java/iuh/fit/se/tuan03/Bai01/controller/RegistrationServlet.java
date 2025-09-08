package iuh.fit.se.tuan03.Bai01.controller;



import iuh.fit.se.tuan03.Bai01.model.Student;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/RegistrationServlet")
public class RegistrationServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String day = request.getParameter("day");
        String month = request.getParameter("month");
        String year = request.getParameter("year");
        String email = request.getParameter("email");
        String mobileNumber = request.getParameter("mobileNumber");
        String gender = request.getParameter("gender");
        String address = request.getParameter("address");
        String city = request.getParameter("city");
        String pinCode = request.getParameter("pinCode");
        String state = request.getParameter("state");
        String country = request.getParameter("country");
        String[] hobbies = request.getParameterValues("hobbies");
        String courses = request.getParameter("courses");

        Student student = new Student();
        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setEmail(email);
        student.setMobileNumber(mobileNumber);
        student.setGender(gender);
        student.setAddress(address);
        student.setCity(city);
        student.setPinCode(pinCode);
        student.setState(state);
        student.setCountry(country);
        student.setHobbies(hobbies);
        student.setCourses(courses);

        try {
            if (day != null && month != null && year != null) {
                String dobStr = year + "-" + month + "-" + day;
                Date dob = new SimpleDateFormat("yyyy-MM-dd").parse(dobStr);
                student.setDateOfBirth(dob);
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }

        request.setAttribute("student", student);
        request.getRequestDispatcher("/result-form.jsp").forward(request, response); // Đường dẫn tuyệt đối từ webapp root
    }
}