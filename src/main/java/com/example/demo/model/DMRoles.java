package com.example.demo.model;


import jakarta.persistence.*;
import lombok.*;

import java.util.Set;
import java.util.HashSet;

@Entity
@Table(name = "\"tblDMRoles\"")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DMRoles {

    @Id
    @Column(name = "\"id\"")
    private int id;

    @Column(name = "\"RoleName\"", length = 50, nullable = false)
    private String roleName;

    // Quan hệ một-nhiều với DMUsersRoles
    @OneToMany(mappedBy = "role", fetch = FetchType.LAZY)
    private Set<DMUsersRoles> usersRoles = new HashSet<>();
}

