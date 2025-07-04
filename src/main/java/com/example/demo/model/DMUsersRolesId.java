package com.example.demo.model;

import java.io.Serializable;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;


//class này để setting khóa chính là 2 trường bên class DMUsersRoles

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class DMUsersRolesId implements Serializable {

    @Column(name = "\"UserID\"", length = 50)
    private String userId;

    @Column(name = "\"RoleID\"")
    private int roleId;
}

