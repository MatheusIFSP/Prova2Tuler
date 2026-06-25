package com.inventory.model;

public class Salesman {
    private int salesmanId;
    private String name;
    private String city;
    private double commission;

    public Salesman() {}

    public Salesman(int salesmanId, String name, String city, double commission) {
        this.salesmanId = salesmanId;
        this.name = name;
        this.city = city;
        this.commission = commission;
    }

    public int getSalesmanId()             { return salesmanId; }
    public void setSalesmanId(int v)       { this.salesmanId = v; }
    public String getName()                { return name; }
    public void setName(String v)          { this.name = v; }
    public String getCity()                { return city; }
    public void setCity(String v)          { this.city = v; }
    public double getCommission()          { return commission; }
    public void setCommission(double v)    { this.commission = v; }
}
