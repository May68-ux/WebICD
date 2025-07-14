package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "\"tblDMRoles\"")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "permissions")       // Loại bỏ list quan hệ khỏi toString để tránh vòng lặp
@EqualsAndHashCode(exclude = "permissions") // Loại bỏ list quan hệ khỏi equals và hashCode
public class DMRoles {

    @Id
    @Column(name = "\"id\"")
    private Integer id;

    @Column(name = "\"RoleName\"", length = 50, nullable = false)
    private String roleName;

    @OneToMany(mappedBy = "role", fetch = FetchType.EAGER)
    @JsonManagedReference   // Quản lý chuỗi quan hệ "cha"
    private List<DMRoleAuthorization> permissions;

}
