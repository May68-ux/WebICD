package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "\"tblDMCang\"")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DMCang {
	
	@Id
	@Column(name = "\"MaCang\"", length = 20, nullable = false)
	String maCang;
	
	@Column(name = "\"TenCang\"", length = 50, nullable = false, columnDefinition = "nvarchar(50)")
	String tenCang;
	
	@JsonProperty("UNLocode")
	@Column(name = "\"UNLocode\"", length = 20)
	String UNLocode;

}
