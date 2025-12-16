/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.spa.dto;

/**
 *
 * @author tranq
 */
public class UserDTO {
    private String userID;
    private String roleID;

    public UserDTO(String userID, String roleID) {
        this.userID = userID;
        this.roleID = roleID;
    }

    public String getUserID() {
        return userID;
    }

    public String getRoleID() {
        return roleID;
    }
}
