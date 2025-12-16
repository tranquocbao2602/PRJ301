/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.spa.dto;

/**
 *
 * @author tranq
 */
public class BranchDTO {
     private int branchID;
    private String branchName;
    private String address;
    private String phone;
    private boolean status;

    public BranchDTO(int branchID, String branchName,
                     String address, String phone, boolean status) {
        this.branchID = branchID;
        this.branchName = branchName;
        this.address = address;
        this.phone = phone;
        this.status = status;
    }

    public int getBranchID() { return branchID; }
    public String getBranchName() { return branchName; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public boolean isStatus() { return status; }
}
