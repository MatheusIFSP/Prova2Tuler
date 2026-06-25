package com.inventory;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.inventory.dao.CustomerDAO;
import com.inventory.model.Customer;

@WebServlet("/novoCustomer")
public class NovoCustomerServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        
        String idStr = request.getParameter("customerId");
        String name = request.getParameter("custName");
        String city = request.getParameter("city");
        String gradeStr = request.getParameter("grade");
        String salesmanIdStr = request.getParameter("salesmanId");
        
        Customer cu = new Customer();
        if (idStr != null && !idStr.isEmpty()) {
            cu.setCustomerId(Integer.parseInt(idStr));
        }
        cu.setCustName(name);
        cu.setCity(city);
        if (gradeStr != null && !gradeStr.isEmpty()) {
            cu.setGrade(Integer.parseInt(gradeStr));
        }
        if (salesmanIdStr != null && !salesmanIdStr.isEmpty()) {
            cu.setSalesmanId(Integer.parseInt(salesmanIdStr));
        }
        
        CustomerDAO dao = new CustomerDAO();
        try {
            dao.insert(cu);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        
        response.sendRedirect("listaCustomer");
    }
}