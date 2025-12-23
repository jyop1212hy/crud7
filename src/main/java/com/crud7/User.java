package com.crud7;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User extends BeasTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    @Column(unique = true)
    private String nickName;

    private String password;

    @Column(unique = true)
    private String email;

    private String vip = "NormalGrade";

    private Boolean staff;

    @Column(unique = true)
    private String phoneNumber;

    private String payment;

    public User() {}

    public User(String name, String nickName, String password, String email, String vip, Boolean staff, String phoneNumber, String payment) {
        this.name = name;
        this.nickName = nickName;
        this.password = password;
        this.email = email;
        this.vip = vip;
        this.staff = staff;
        this.phoneNumber = phoneNumber;
        this.payment = payment;
    }

    public void update(String name, String nickName, String password, String email, String vip, Boolean staff, String phoneNumber, String payment) {
        this.name = name;
        this.nickName = nickName;
        this.password = password;
        this.email = email;
        this.vip = vip;
        this.staff = staff;
        this.phoneNumber = phoneNumber;
        this.payment = payment;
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
