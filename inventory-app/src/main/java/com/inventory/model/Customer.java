package com.inventory.model;

public class Customer {
    private int customerId;
    private String custName;
    private String city;
    private int grade;
    private int salesmanId;

    public Customer() {}

    public Customer(int customerId, String custName, String city, int grade, int salesmanId) {
        this.customerId = customerId;
        this.custName   = custName;
        this.city       = city;
        this.grade      = grade;
        this.salesmanId = salesmanId;
    }

    public int getCustomerId()           { return customerId; }
    public void setCustomerId(int v)     { this.customerId = v; }
    public String getCustName()          { return custName; }
    public void setCustName(String v)    { this.custName = v; }
    public String getCity()              { return city; }
    public void setCity(String v)        { this.city = v; }
    public int getGrade()                { return grade; }
    public void setGrade(int v)          { this.grade = v; }
    public int getSalesmanId()           { return salesmanId; }
    public void setSalesmanId(int v)     { this.salesmanId = v; }
}
