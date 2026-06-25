package com.inventory;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.inventory.dao.OrderDAO;
import com.inventory.model.Order;

@WebServlet("/listaOrder")
public class ListaOrderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        OrderDAO dao = new OrderDAO();
        try {
            List<Order> lista = dao.listAll();
            request.setAttribute("orders", lista);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        
        RequestDispatcher rd = request.getRequestDispatcher("/listaOrder.jsp");
        rd.forward(request, response);
    }
}