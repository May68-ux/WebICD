package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "\"tblDMRoleAuthorizations\"")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DMRoleAuthorization {

	@Id
	@Column(name = "id", length = 50)
	private String id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "role_id")
	private DMRoles role;

	@Column(name = "description", columnDefinition = "nvarchar(50)")
	private String description;
}
