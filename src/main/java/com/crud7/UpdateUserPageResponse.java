package com.crud7;

public class UpdateUserPageResponse {

    private String name;
    private String nickName;
    private String email;
    private String vip;
    private Boolean staff;
    private String phoneNumber;
    private String payment;

    public UpdateUserPageResponse(String name, String nickName, String email, String vip, Boolean staff, String phoneNumber, String payment) {
        this.name = name;
        this.nickName = nickName;
        this.email = email;
        this.vip = vip;
        this.staff = staff;
        this.phoneNumber = phoneNumber;
        this.payment = payment;
    }

    public static UpdateUserPageResponse of(User user) {
        return new UpdateUserPageResponse(
                user.getId(),
                user.getName(),
                user.getNickName(),
                user.getEmail(),
                user.getVip(),
                user.getStaff(),
                user.getPhoneNumber()
        );
    }

    public String getName() {
        return name;
    }

    public String getNickName() {
        return nickName;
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
