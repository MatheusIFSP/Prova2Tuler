package com.inventory;

import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.inventory.dao.OrderDAO;
import com.inventory.model.Order;

@WebServlet("/novoOrder")
public class NovoOrderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        
        String ordNoStr = request.getParameter("ordNo");
        String purchAmtStr = request.getParameter("purchAmt");
        String ordDateStr = request.getParameter("ordDate");
        String customerIdStr = request.getParameter("customerId");
        String salesmanIdStr = request.getParameter("salesmanId");
        
        Order o = new Order();
        if (ordNoStr != null && !ordNoStr.isEmpty()) {
            o.setOrdNo(Integer.parseInt(ordNoStr));
        }
        if (purchAmtStr != null && !purchAmtStr.isEmpty()) {
            o.setPurchAmt(Double.parseDouble(purchAmtStr));
        }
        
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            if (ordDateStr != null && !ordDateStr.isEmpty()) {
                java.util.Date parsedDate = sdf.parse(ordDateStr);
                o.setOrdDate(new java.sql.Date(parsedDate.getTime()));
            }
        } catch (ParseException e) {
            throw new ServletException("Formato de data inválido. Use AAAA-MM-DD", e);
        }
        
        if (customerIdStr != null && !customerIdStr.isEmpty()) {
            o.setCustomerId(Integer.parseInt(customerIdStr));
        }
        if (salesmanIdStr != null && !salesmanIdStr.isEmpty()) {
            o.setSalesmanId(Integer.parseInt(salesmanIdStr));
        }
        
        OrderDAO dao = new OrderDAO();
        try {
            dao.insert(o);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        
        response.sendRedirect("listaOrder");
    }
}