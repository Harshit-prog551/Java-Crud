package com.Harshit;

import com.Harshit.entity.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/controller")
public class Controller extends HttpServlet {

    Model db;

    @Override
    public void init() throws ServletException {
        db = new Model();
    }

    protected void service(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String action = req.getParameter("action");

        if ("view".equals(action)) {
            List<Student> students = db.read();

            for (Student s : students) {
                out.println("<tr>");
                out.println("<td>" + s.getName() + "</td>");
                out.println("<td>" + s.getEmail() + "</td>");
                out.println("<td>" + s.getAge() + "</td>");
                out.println("<td>" + s.getGender() + "</td>");
                out.println("<td>"
                        + "<button class='edit' data-uid='" + s.getId() + "'>Edit</button> "
                        + "<button class='delete' data-uid='" + s.getId() + "'>Delete</button>"
                        + "</td>");
                out.println("</tr>");
                out.println("</tr>");
            }
        }

        if ("insert".equals(action)) {
            String name = req.getParameter("name");
            String email = req.getParameter("email");
            String ageStr = req.getParameter("age");
            String gender = req.getParameter("gender");

            if (name != null && !name.isEmpty() &&
                    email != null && !email.isEmpty() &&
                    ageStr != null && !ageStr.isEmpty() &&
                    gender != null && !gender.isEmpty()&&
                    !gender.equalsIgnoreCase("select gender")&&
                    email.matches("^(?=.{6,30}@gmail\\.com$)[a-zA-Z0-9]+([._]?[a-zA-Z0-9]+)*@gmail\\.com$") ) {

                int age = Integer.parseInt(ageStr);
                db.insert(name, email, age, gender);
                out.print("User data inserted successfully");

            } else {
                out.print("Fill all the fields or Valid values");
            }
        }

        if ("update".equals(action)) {
            String idStr = req.getParameter("id");
            String name = req.getParameter("name");
            String email = req.getParameter("email");
            String ageStr = req.getParameter("age");
            String gender = req.getParameter("gender");


            if (idStr != null && !idStr.isEmpty() &&
                    name != null && !name.isEmpty() &&
                    email != null && !email.isEmpty() &&
                    ageStr != null && !ageStr.isEmpty() &&
                    gender != null && !gender.isEmpty()&&
                    !gender.equalsIgnoreCase("Select gender")&&
                    email.matches("^(?=.{6,30}@gmail\\.com$)[a-zA-Z0-9]+([._]?[a-zA-Z0-9]+)*@gmail\\.com$") ) {

                int id = Integer.parseInt(idStr);
                int age = Integer.parseInt(ageStr);

                db.update(id, name, email, age, gender);
                out.print("User updated successfully");

            } else {
                out.print("fill all the fields or Valid values");
            }
        }


        if ("delete".equals(action)) {

            String idStr = req.getParameter("id");

            if (idStr != null && !idStr.isEmpty()) {

                int id = Integer.parseInt(idStr);
                db.delete(id);
                out.print("User data deleted");

            } else {
                out.print("User data not deleted");
            }
        }

        if ("edit".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            Student user = db.getUserById(id);

            resp.setContentType("application/json");
            out = resp.getWriter();

            if (user != null) {
                out.print("{"
                        + "\"id\":" + user.getId() + ","
                        + "\"name\":\"" + user.getName() + "\","
                        + "\"email\":\"" + user.getEmail() + "\","
                        + "\"age\":" + user.getAge() + ","
                        + "\"gender\":\"" + user.getGender() + "\""
                        + "}");
            } else {
                out.print("{}");
            }
            out.flush();
        }


    }
}
