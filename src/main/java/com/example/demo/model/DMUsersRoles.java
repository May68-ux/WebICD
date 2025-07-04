package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;


@Entity
@Table(name = "\"tblDMUsersRoles\"")
@IdClass(DMUsersRolesId.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DMUsersRoles {

    @Id
    @Column(name = "\"UserID\"", length = 50)
    private String userId;

    @Id
    @Column(name = "\"RoleID\"")
    private int roleId;

    // Liên kết UserID tới DMLogin.id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "\"UserID\"", referencedColumnName = "\"id\"", insertable = false, updatable = false)
    private DMLogin user;

    // Liên kết RoleID tới DMRoles.id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "\"RoleID\"", referencedColumnName = "\"id\"", insertable = false, updatable = false)
    private DMRoles role;

    // Nếu cần truy xuất nhom của user để kiểm tra, có thể thêm getter tiện lợi
    public int getUserNhom() {
        return user != null ? user.getNhom() : -1;
    }
}


