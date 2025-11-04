package model;

import java.math.BigDecimal;

public class Voucher {
    private int voucherId;
    private String voucherCode;
    private String description; // Optional
    private BigDecimal discountPercent; // Ví dụ: 15.00 cho 15%
    private String category;  // Ví dụ: "Fashion", "Electronics"
    private String status;    // Giá trị: "Active", "Inactive", "Expired"

    // Constructors
    public Voucher() {
    }

    public Voucher(int voucherId, String voucherCode, String description, BigDecimal discountPercent, String category, String status) {
        this.voucherId = voucherId;
        this.voucherCode = voucherCode;
        this.description = description;
        this.discountPercent = discountPercent;
        this.category = category;
        this.status = status;
    }

    // Getters and Setters
    public int getVoucherId() {
        return voucherId;
    }

    public void setVoucherId(int voucherId) {
        this.voucherId = voucherId;
    }

    public String getVoucherCode() {
        return voucherCode;
    }

    public void setVoucherCode(String voucherCode) {
        this.voucherCode = voucherCode;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(BigDecimal discountPercent) {
        this.discountPercent = discountPercent;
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
    
    @Override
    public String toString() {
        return "Voucher{voucherId=" + voucherId 
                + ", voucherCode=" + voucherCode 
                + ", discountPercent=" + discountPercent 
                + ", category=" + category 
                + ", status=" + status + "}";
    }
}
