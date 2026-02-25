package com.training.servlet;

import java.io.IOException;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.training.entity.User;
import com.training.dto.DbUtil;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    String username = request.getParameter("userName");
    String password = request.getParameter("password");

    System.out.println("USERNAME = [" + username + "]");
    System.out.println("PASSWORD = [" + password + "]");

    EntityManager em = DbUtil.getEntityManager();

    try {
        User user = em.createQuery(
                "FROM User u WHERE u.name = :uname AND u.password = :pwd",
                User.class)
                .setParameter("uname", username.trim())
                .setParameter("pwd", password.trim())
                .getSingleResult();

        response.getWriter().println("Login Successful");

    } catch (NoResultException e) {
        response.getWriter().println("Invalid username or password");
    } finally {
        em.close();
    }
}
}