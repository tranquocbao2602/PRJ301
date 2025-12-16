/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.spa.controller;

import com.spa.dao.BranchDAO;
import com.spa.dto.BranchDTO;
import com.spa.dto.UserDTO;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author tranq
 */
public class ManageBranchController extends HttpServlet {

   
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
         HttpSession session = request.getSession(false);
        UserDTO user = (UserDTO) session.getAttribute("USER");

        if (user == null) {
            response.sendRedirect("jsp/login.jsp");
            return;
        }

        String role = user.getRoleID();
        BranchDAO dao = new BranchDAO();

        try {
            String method = request.getParameter("method");

            if ("ADM".equals(role)) {
                if ("create".equals(method)) {
                    dao.create(new BranchDTO(
                        0,
                        request.getParameter("branchName"),
                       request.getParameter("address"),
                        request.getParameter("phone"),
                        true
                    ));
                } else if ("update".equals(method)) {
                    dao.update(new BranchDTO(
                        Integer.parseInt(request.getParameter("branchID")),
                        request.getParameter("branchName"),
                        request.getParameter("address"),
                        request.getParameter("phone"),
                        true
                    ));
                } else if ("deactivate".equals(method)) {
                    dao.deactivate(Integer.parseInt(request.getParameter("branchID")));
                }
            }
            request.setAttribute("LIST", dao.getAll());

        } catch (Exception e) {
            e.printStackTrace();
        }

        request.getRequestDispatcher("/jsp/branch.jsp").forward(request, response);    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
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
