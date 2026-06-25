package com.inventory;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.inventory.dao.SalesmanDAO;

@WebServlet("/removeSalesman")
public class RemoveSalesmanServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String idStr = request.getParameter("id");
        
        if (idStr != null && !idStr.isEmpty()) {
            int id = Integer.parseInt(idStr);
            
            SalesmanDAO dao = new SalesmanDAO();
            try {
                dao.delete(id);
            } catch (SQLException e) {
                throw new ServletException("Erro ao deletar o vendedor no banco de dados.", e);
            }
        }
        
        response.sendRedirect("listaSalesman");
    }
}