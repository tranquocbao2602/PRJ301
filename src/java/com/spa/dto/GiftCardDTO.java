/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.spa.dto;
import java.sql.Date;
/**
 *
 * @author tranq
 */
public class GiftCardDTO {
    private int giftCardID;
    private String code;
    private double initialBalance;
    private double currentBalance;
    private Date expiryDate;
    private boolean status;

    public GiftCardDTO(int giftCardID, String code, double initialBalance,
                       double currentBalance, Date expiryDate, boolean status) {
        this.giftCardID = giftCardID;
        this.code = code;
        this.initialBalance = initialBalance;
        this.currentBalance = currentBalance;
        this.expiryDate = expiryDate;
        this.status = status;
    }

    public int getGiftCardID() { return giftCardID; }
    public String getCode() { return code; }
    public double getInitialBalance() { return initialBalance; }
    public double getCurrentBalance() { return currentBalance; }
    public Date getExpiryDate() { return expiryDate; }
    public boolean isStatus() { return status; }
}
