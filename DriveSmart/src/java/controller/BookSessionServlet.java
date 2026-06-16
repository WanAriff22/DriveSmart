package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.SessionBean;
import dao.SessionDAO;

@WebServlet(name = "BookSessionServlet", urlPatterns = {"/BookSessionServlet"})
public class BookSessionServlet extends HttpServlet {
    
    private SessionDAO sessionDAO;
    
    @Override
    public void init() {
        sessionDAO = new SessionDAO();
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
       SessionBean newSession = new SessionBean();
       newSession.setStudent_name(request.getParameter("student_name"));
       newSession.setBranch_location(request.getParameter("branch_location"));
       newSession.setLesson_type(request.getParameter("lesson_type"));
       newSession.setStatus("Booked");
       response.sendRedirect("ScheduleServlet.java");
    }
}