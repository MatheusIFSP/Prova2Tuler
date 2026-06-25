package com.inventory;

import java.util.ArrayList;
import java.util.List;
import com.inventory.model.Customer;
import com.inventory.model.Salesman;
import com.inventory.model.Order;

public class Banco {

    private static List<Customer> listaClientes = new ArrayList<>();
    private static List<Salesman> listaVendedores = new ArrayList<>();
    private static List<Order> listaOrdens = new ArrayList<>();
    private static Integer chaveSequencial = 1;

    static {

        Salesman s1 = new Salesman();
        s1.setSalesmanId(1);
        s1.setName("Wellington Tuler");
        s1.setCity("Cubatão");
        s1.setCommission(0.15);
        listaVendedores.add(s1);

        Customer c1 = new Customer();
        c1.setCustomerId(1);
        c1.setCustName("Matheus Fernandes");
        c1.setCity("Santos");
        c1.setGrade(100);
        c1.setSalesmanId(1);
        listaClientes.add(c1);
    }

    public void adiciona(Customer customer) {
        customer.setCustomerId(Banco.chaveSequencial++);
        listaClientes.add(customer);
    }

    public List<Customer> getCustomers() {
        return Banco.listaClientes;
    }

    public void adiciona(Salesman salesman) {
        salesman.setSalesmanId(Banco.chaveSequencial++);
        listaVendedores.add(salesman);
    }

    public List<Salesman> getSalesmen() {
        return Banco.listaVendedores;
    }

    public void adiciona(Order order) {
        order.setOrdNo(Banco.chaveSequencial++);
        listaOrdens.add(order);
    }

    public List<Order> getOrders() {
        return Banco.listaOrdens;
    }
}