package com.inventory;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import com.inventory.dao.SalesmanDAO;
import com.inventory.model.Salesman;

@WebServlet("/listaSalesman")
public class ListaSalesmanServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        com.inventory.dao.SalesmanDAO dao = new com.inventory.dao.SalesmanDAO();
        try {
            java.util.List<com.inventory.model.Salesman> lista = dao.listAll();
            request.setAttribute("salesmen", lista);
        } catch (java.sql.SQLException e) {
            throw new ServletException(e);
        }
        
        request.getRequestDispatcher("/listaSalesman.jsp").forward(request, response);
    }
}