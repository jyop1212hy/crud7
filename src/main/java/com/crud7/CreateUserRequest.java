package com.crud7;

public class CreateUserRequest {

    private String name;
    private String nickName;
    private String password;
    private String email;
    private String vip;
    private Boolean staff;
    private String phoneNumber;
    private String payment;

    public CreateUserRequest(String name, String nickName, String password, String email, String vip, Boolean staff, String phoneNumber, String payment) {
        this.name = name;
        this.nickName = nickName;
        this.password = password;
        this.email = email;
        this.vip = vip;
        this.staff = staff;
        this.phoneNumber = phoneNumber;
        this.payment = payment;
    }

    public String getName() {
        return name;
    }

    public String getNickName() {
        return nickName;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public String getVip() {
        return vip;
    }

    public Boolean getStaff() {
        return staff;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getPayment() {
        return payment;
    }
}
