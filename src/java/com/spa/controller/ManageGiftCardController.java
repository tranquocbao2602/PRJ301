/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.spa.controller;

import com.spa.dao.GiftCardDAO;
import com.spa.dto.GiftCardDTO;
import com.spa.dto.UserDTO;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author tranq
 */
public class ManageGiftCardController extends HttpServlet {

 
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        HttpSession session = request.getSession(false);
        UserDTO user = (UserDTO) session.getAttribute("USER");

        if (user == null) {
            response.sendRedirect("jsp/login.jsp");
            return;
        }

        String role = user.getRoleID();
        GiftCardDAO dao = new GiftCardDAO();

        try {
            String method = request.getParameter("method");

            if ("ADM".equals(role)) {
                if ("create".equals(method)) {
                    dao.create(new GiftCardDTO(
                        0,
                        request.getParameter("code"),
                        Double.parseDouble(request.getParameter("balance")),
                        0,
                        Date.valueOf(request.getParameter("expiryDate")),
                        true
                    ));
                } else if ("topup".equals(method)) {
                    dao.topUp(
                        Integer.parseInt(request.getParameter("id")),
                        Double.parseDouble(request.getParameter("amount"))
                    );
                } else if ("deactivate".equals(method)) {
                    dao.deactivate(Integer.parseInt(request.getParameter("id")));
                }
            }
            // STF + USR chỉ xem
            request.setAttribute("LIST", dao.getAll());

        } catch (Exception e) {
            e.printStackTrace();
        }

        request.getRequestDispatcher("/jsp/giftcard.jsp").forward(request, response);
    }


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
