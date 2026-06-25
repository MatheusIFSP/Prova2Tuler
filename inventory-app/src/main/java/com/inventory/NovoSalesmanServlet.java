package com.inventory;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.inventory.dao.SalesmanDAO;
import com.inventory.model.Salesman;

@WebServlet("/novoSalesman")
public class NovoSalesmanServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        
        String idStr = request.getParameter("salesmanId");
        String name = request.getParameter("name");
        String city = request.getParameter("city");
        String commissionStr = request.getParameter("commission");
        
        Salesman s = new Salesman();
        if (idStr != null && !idStr.isEmpty()) {
            s.setSalesmanId(Integer.parseInt(idStr));
        }
        s.setName(name);
        s.setCity(city);
        if (commissionStr != null && !commissionStr.isEmpty()) {
            s.setCommission(Double.parseDouble(commissionStr));
        }
        
        SalesmanDAO dao = new SalesmanDAO();
        try {
            dao.insert(s);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        
        response.sendRedirect("listaSalesman");
    }
}