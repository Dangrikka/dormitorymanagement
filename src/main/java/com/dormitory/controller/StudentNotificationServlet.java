package com.dormitory.controller;

import com.dormitory.dao.NotificationDAO;
import com.dormitory.model.Notification;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class StudentNotificationServlet extends HttpServlet {
    private NotificationDAO notificationDAO;

    @Override
    public void init() throws ServletException {
        notificationDAO = new NotificationDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<Notification> notifications = notificationDAO.getAll();
        request.setAttribute("notifications", notifications);
        
        request.getRequestDispatcher("/views/portal/notifications.jsp").forward(request, response);
    }
}
