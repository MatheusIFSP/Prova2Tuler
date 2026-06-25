package com.inventory;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.inventory.dao.CustomerDAO;
import com.inventory.dao.SalesmanDAO;
import com.inventory.model.Customer;
import com.inventory.model.Salesman;

@WebServlet("/exibeFormOrder")
public class ExibeFormOrderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        CustomerDAO customerDAO = new CustomerDAO();
        SalesmanDAO salesmanDAO = new SalesmanDAO();
        
        try {
            List<Customer> customers = customerDAO.listAll();
            List<Salesman> salesmen = salesmanDAO.listAll();
            
            request.setAttribute("customers", customers);
            request.setAttribute("salesmen", salesmen);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        
        request.getRequestDispatcher("/formNovoOrder.jsp").forward(request, response);
    }
}