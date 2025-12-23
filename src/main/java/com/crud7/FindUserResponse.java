package com.crud7;

public class FindUserResponse {

    private final Long id;
    private final String name;
    private final String nickName;
    private final String email;
    private final String vip;
    private final Boolean staff;
    private final String phoneNumber;

    public FindUserResponse(Long id, String name, String nickName, String email, String vip, Boolean staff, String phoneNumber) {
        this.id = id;
        this.name = name;
        this.nickName = nickName;
        this.email = email;
        this.vip = vip;
        this.staff = staff;
        this.phoneNumber = phoneNumber;
    }

    public static FindUserResponse of(User user) {
        return new FindUserResponse(
                user.getId(),
                user.getName(),
                user.getNickName(),
                user.getEmail(),
                user.getVip(),
                user.getStaff(),
                user.getPhoneNumber()
        );
    }

    public Long getId() {
        return id;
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
}
