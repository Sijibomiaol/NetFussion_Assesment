package com.netfussion.model;

import java.util.Date;

public class BankFixedAsset {
    private int id;
    private String categoryId;
    private String assetsName;
    private double assetsAmount;
    private int durationMonths;
    private Date purchasedDate;
    private String branch;
    private Date lastDepDate;
    private String status;

    public BankFixedAsset() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCategoryId() { return categoryId; }
    public void setCategoryId(String categoryId) { this.categoryId = categoryId; }

    public String getAssetsName() { return assetsName; }
    public void setAssetsName(String assetsName) { this.assetsName = assetsName; }

    public double getAssetsAmount() { return assetsAmount; }
    public void setAssetsAmount(double assetsAmount) { this.assetsAmount = assetsAmount; }

    public int getDurationMonths() { return durationMonths; }
    public void setDurationMonths(int durationMonths) { this.durationMonths = durationMonths; }

    public Date getPurchasedDate() { return purchasedDate; }
    public void setPurchasedDate(Date purchasedDate) { this.purchasedDate = purchasedDate; }

    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }

    public Date getLastDepDate() { return lastDepDate; }
    public void setLastDepDate(Date lastDepDate) { this.lastDepDate = lastDepDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

