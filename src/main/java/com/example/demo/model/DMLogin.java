package com.example.demo.model;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "\"tblDMLogin\"")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DMLogin {

    @Id
    @Column(length = 50, name = "\"id\"")
    private String id; // → dùng để đăng nhập

    @Column(length = 50, nullable = false, columnDefinition = "nvarchar(50)", name = "\"UserName\"")
    private String userName; // → tên hiển thị

    @Lob
    @Column(nullable = false, name = "\"Pass\"", columnDefinition = "nvarchar(max)")
    private String pass; // → mật khẩu (đã mã hoá)

    @Column(length = 50, name = "\"Email\"")
    private String email;

    @Column(length = 50, name = "\"EmailConfirmed\"")
    private String emailConfirmed;

    @Column(length = 50, name = "\"SecurityStamp\"")
    private String securityStamp;

    @Column(length = 20, name = "\"PhoneNumber\"")
    private String phoneNumber;

    @Column(length = 20, name = "\"PhoneNumberConfirmed\"")
    private String phoneNumberConfirmed;

    @Column(name = "\"TwoFactorEnabled\"")
    private boolean twoFactorEnabled;
    
    @Column(name = "\"LockoutEnabled\"")
    private boolean lockoutEnabled;
    
    @Column(name = "\"AccessFailedCount\"")
    private int accessFailedCount;

    @Column(length = 20, name = "\"MaKH\"")
    private String maKH;

    @Column(name = "\"Status\"")
    private boolean status; // → true = còn hoạt động
    
    @Column(name = "\"Nhom\"")
    private int nhom; // → mã nhóm (có thể dùng làm role)
    
    @JsonIgnore
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private Set<DMUsersRoles> userRoles;



}

