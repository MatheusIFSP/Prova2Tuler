package com.inventory;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.inventory.dao.OrderDAO;

@WebServlet("/removeOrder")
public class RemoveOrderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String idStr = request.getParameter("id");
        
        if (idStr != null && !idStr.isEmpty()) {
            int id = Integer.parseInt(idStr);
            
            OrderDAO dao = new OrderDAO();
            try {
                dao.delete(id);
            } catch (SQLException e) {
                throw new ServletException("Erro ao deletar a ordem de venda no banco de dados.", e);
            }
        }
        
        response.sendRedirect("listaOrder");
    }
}