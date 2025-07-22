package com.example.demo.model;


import com.fasterxml.jackson.annotation.JsonIgnore;

//import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity; 
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
    @NotBlank(message = "ID không được để trống")
    @Size(max = 50, message = "ID tối đa 50 ký tự")
    @Column(length = 50, name = "\"id\"")
    private String id; // → dùng để đăng nhập

    @NotBlank(message = "User name không được để trống")
    @Size(max = 50, message = "User name tối đa 50 ký tự")
    @Column(length = 50, nullable = false, columnDefinition = "nvarchar(50)", name = "\"UserName\"")
    private String userName; // → tên hiển thị

    @NotBlank(message = "Password không được để trống")
    @Size(min = 6, message = "Password tối thiểu 6 ký tự")
    @Lob
    @Column(nullable = false, name = "\"Pass\"", columnDefinition = "nvarchar(max)")
    @JsonIgnore
    private String pass; // → mật khẩu (đã mã hoá)

    @Email(message = "Email không đúng định dạng")
    @Size(max = 50, message = "Email tối đa 50 ký tự")
    @Column(length = 50, name = "\"Email\"")
    @JsonIgnore
    private String email;

    @Column(length = 50, name = "\"EmailConfirmed\"")
    @JsonIgnore
    private String emailConfirmed;

    @Column(length = 50, name = "\"SecurityStamp\"")
    private String securityStamp;

    @Column(length = 20, name = "\"PhoneNumber\"")
    @JsonIgnore
    private String phoneNumber;

    @Column(length = 20, name = "\"PhoneNumberConfirmed\"")
    @JsonIgnore
    private String phoneNumberConfirmed;

    @Column(name = "\"TwoFactorEnabled\"")
    private Boolean twoFactorEnabled;
    
    @Column(name = "\"LockoutEnabled\"")
    private Boolean lockoutEnabled;
    
    @Column(name = "\"AccessFailedCount\"")
    private Integer accessFailedCount;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "\"MaKH\"", referencedColumnName = "\"MaKH\"")
    private DMKhachHang khachHang;


    @Column(name = "\"Status\"")
    private Boolean status; // → true = còn hoạt động
    
    @NotNull(message = "Nhóm không được để trống")
    @Column(name = "\"Nhom\"")
    private Integer nhom; // → mã nhóm (có thể dùng làm role)
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "\"Nhom\"", referencedColumnName = "\"id\"", insertable = false, updatable = false)
    private DMRoles role;




}

