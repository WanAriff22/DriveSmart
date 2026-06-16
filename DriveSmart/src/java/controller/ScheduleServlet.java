package controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.SessionBean;
import dao.SessionDAO;

@WebServlet(name = "ScheduleServlet", urlPatterns = {"/ScheduleServlet"})
public class ScheduleServlet extends HttpServlet {

    private SessionDAO sessionDAO = new SessionDAO();
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        List<SessionBean> sessionList = sessionDAO.getAllSessions();
        request.setAttribute("sessionList", sessionList);
        request.getRequestDispatcher("schedule.jsp").forward(request, response);
    }
}