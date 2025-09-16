package g50.groups.Servlet;

import g50.groups.model.Groups;
import g50.groups.model.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

import static g50.groups.config.StartStopListener.entityManagerFactory;

@WebServlet("/student")
public class StudentServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        List<Student> students = entityManager.createQuery("from Student ", Student.class).getResultList();
        List<Groups> groups = entityManager
                .createQuery("from Groups", Groups.class)
                .getResultList();
        req.setAttribute("groups", groups);
        req.setAttribute("students", students);
        req.getRequestDispatcher("students.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        entityManager.getTransaction().begin();
        String action = req.getParameter("action");
        if ("delete".equals(action)) {
            Integer id = Integer.parseInt(req.getParameter("id"));
            Student student = entityManager.find(Student.class, id);
            if (student != null) entityManager.remove(student);
            entityManager.getTransaction().commit();
            resp.sendRedirect("/Student-table/student");

        } else if ("update".equals(action)) {
            Integer id = Integer.parseInt(req.getParameter("id"));
            Student student = entityManager.find(Student.class, id);
            if (student != null) {
                student.setFirstName(req.getParameter("firstName"));
                student.setLastName(req.getParameter("lastName"));
                student.setEmail(req.getParameter("email"));
                student.setPhoneNumber(req.getParameter("phoneNumber"));
                String groupIdStr = req.getParameter("groupId");
                if (groupIdStr != null && !groupIdStr.isEmpty()) {
                    Integer groupId = Integer.parseInt(groupIdStr);
                    Groups group = entityManager.find(Groups.class, groupId);
                    student.setGroup(group);
                }

                entityManager.merge(student);
                entityManager.getTransaction().commit();
                resp.sendRedirect("/Student-table/student");
            }
        } else {
            String firstName = req.getParameter("firstName");
            String lastName = req.getParameter("lastName");
            String email = req.getParameter("email");
            String phoneNumber = req.getParameter("phoneNumber");
            String groupIdStr = req.getParameter("groupId");

            Integer groupId = null;
            if (groupIdStr != null && !groupIdStr.isEmpty()) {
                groupId = Integer.parseInt(groupIdStr);
            }
            Groups group = entityManager.find(Groups.class, groupId);
            Student student = new Student(
                    null,
                    firstName,
                    lastName,
                    email,
                    phoneNumber,
                    group
            );
            entityManager.persist(student);
            entityManager.getTransaction().commit();
            resp.sendRedirect("/Student-table/student");
        }

    }
}
