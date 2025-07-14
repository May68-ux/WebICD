package com.example.demo.model;


//import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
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
    private Boolean twoFactorEnabled;
    
    @Column(name = "\"LockoutEnabled\"")
    private Boolean lockoutEnabled;
    
    @Column(name = "\"AccessFailedCount\"")
    private Integer accessFailedCount;

//    @JsonIgnore
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "\"MaKH\"", referencedColumnName = "\"MaKH\"")
    private DMKhachHang KhachHang;


    @Column(name = "\"Status\"")
    private Boolean status; // → true = còn hoạt động
    
    @Column(name = "\"Nhom\"")
    private Integer nhom; // → mã nhóm (có thể dùng làm role)
    
//    @JsonIgnore
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "\"Nhom\"", referencedColumnName = "\"id\"", insertable = false, updatable = false)
    private DMRoles role;




}

