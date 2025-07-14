package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "\"tblDMRoleAuthorizations\"")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "role")               // Loại bỏ quan hệ role khỏi toString
@EqualsAndHashCode(exclude = "role")     // Loại bỏ quan hệ role khỏi equals và hashCode
public class DMRoleAuthorization {

    @Id
    @Column(name = "\"id\"", length = 50)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "\"role_id\"")
    @JsonBackReference   // Tham chiếu ngược về "cha"
    private DMRoles role;

    @Column(name = "\"description\"", columnDefinition = "nvarchar(50)")
    private String description;
}
