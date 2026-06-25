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
import com.inventory.dao.CustomerDAO;
import com.inventory.model.Customer;

@WebServlet("/listaCustomer")
public class ListaCustomerServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        CustomerDAO dao = new CustomerDAO();
        try {
            List<Customer> lista = dao.listAll();
            request.setAttribute("customers", lista);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        
        RequestDispatcher rd = request.getRequestDispatcher("/listaCustomer.jsp");
        rd.forward(request, response);
    }
}