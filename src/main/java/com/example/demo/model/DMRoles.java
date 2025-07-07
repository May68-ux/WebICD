package com.example.demo.model;


import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "\"tblDMRoles\"")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DMRoles {

    @Id
    @Column(name = "\"id\"")
    private Integer id;

    @Column(name = "\"RoleName\"", length = 50, nullable = false)
    private String roleName;

    @OneToMany(mappedBy = "role", fetch = FetchType.LAZY)
    private Set<DMRoleAuthorization> permissions;

}

