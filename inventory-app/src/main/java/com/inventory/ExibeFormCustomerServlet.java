package com.inventory;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.inventory.dao.SalesmanDAO;
import com.inventory.model.Salesman;

@WebServlet("/exibeFormCustomer")
public class ExibeFormCustomerServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        SalesmanDAO dao = new SalesmanDAO();
        try {
            List<Salesman> listaVendedores = dao.listAll();
            request.setAttribute("salesmen", listaVendedores);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        
        request.getRequestDispatcher("/formNovoCustomer.jsp").forward(request, response);
    }
}