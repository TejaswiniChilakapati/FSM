package com.user.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class User {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	Long id;

	String username;
	String email;
	String password;

	Long roleId;
	Long locationId;

	String phoneNumber;

	String status;


	LocalDateTime createdAt;
	LocalDateTime updatedAt;

	Long createdBy;
	Long updatedBy;

}
