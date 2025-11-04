package model;

import java.math.BigDecimal;
import java.util.Date;

public class HotDeal {
    private int dealId;
    private String dealName;
    private String description; // Optional
    private BigDecimal discountAmount;
    private String category;  // Ví dụ: "Fashion", "Electronics"
    private String status;    // Giá trị: "Active", "Inactive", "Expired"
    private Date expirationDate;

    // Constructors
    public HotDeal() {
    }

    public HotDeal(int dealId, String dealName, String description, BigDecimal discountAmount, String category, String status, Date expirationDate) {
        this.dealId = dealId;
        this.dealName = dealName;
        this.description = description;
        this.discountAmount = discountAmount;
        this.category = category;
        this.status = status;
        this.expirationDate = expirationDate;
    }

    // Getters and Setters
    public int getDealId() {
        return dealId;
    }

    public void setDealId(int dealId) {
        this.dealId = dealId;
    }

    public String getDealName() {
        return dealName;
    }

    public void setDealName(String dealName) {
        this.dealName = dealName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getDiscountAmount() {
        return discountAmount;
    }

    public void setDiscountAmount(BigDecimal discountAmount) {
        this.discountAmount = discountAmount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(Date expirationDate) {
        this.expirationDate = expirationDate;
    }
    
    @Override
    public String toString() {
        return "HotDeal{dealId=" + dealId 
                + ", dealName=" + dealName 
                + ", discountAmount=" + discountAmount 
                + ", category=" + category 
                + ", status=" + status 
                + ", expirationDate=" + expirationDate + "}";
    }
}
