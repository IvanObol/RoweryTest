package com.example.rowerytest.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Entity
@Data
@Table (name = "app_users")

public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "UserName cannot be empty")
    @Length(min = 3, max = 12, message = "min username length is - 3, max - 12")
    @Column(unique = true, length = 12)
    private String username;

    @NotBlank(message = "Name cannot be empty")
    @Length(min = 1, max = 15, message = "FirstName length max 15 char")
    private String firstName;

    @NotBlank(message = "Name cannot be empty")
    @Length(min = 1, max = 15, message = "LastName length max 15 char")
    private String lastName;

    @NotBlank(message = "Email cannot be empty")
    @Email
    @Column(unique = true, length = 30)
    @Length(min = 4, max = 30)
    private String email;

}
