package com.inventory.model;

import java.sql.Date;

public class Order {
    private int ordNo;
    private double purchAmt;
    private Date ordDate;
    private int customerId;
    private int salesmanId;

    public Order() {}

    public Order(int ordNo, double purchAmt, Date ordDate, int customerId, int salesmanId) {
        this.ordNo      = ordNo;
        this.purchAmt   = purchAmt;
        this.ordDate    = ordDate;
        this.customerId = customerId;
        this.salesmanId = salesmanId;
    }

    public int getOrdNo()               { return ordNo; }
    public void setOrdNo(int v)         { this.ordNo = v; }
    public double getPurchAmt()         { return purchAmt; }
    public void setPurchAmt(double v)   { this.purchAmt = v; }
    public Date getOrdDate()            { return ordDate; }
    public void setOrdDate(Date v)      { this.ordDate = v; }
    public int getCustomerId()          { return customerId; }
    public void setCustomerId(int v)    { this.customerId = v; }
    public int getSalesmanId()          { return salesmanId; }
    public void setSalesmanId(int v)    { this.salesmanId = v; }
}
