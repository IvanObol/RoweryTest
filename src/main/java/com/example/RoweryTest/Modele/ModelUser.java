package com.example.RoweryTest.Modele;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.hibernate.annotations.AnyDiscriminatorImplicitValues;
import org.hibernate.validator.constraints.Length;

@Entity
@Data
@Table (name = "User")

public class ModelUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "UserName cant be empty")
    @Length(min = 3, max = 12, message = "min username length is - 3, max - 12")
    @Column(unique = true, length = 12)
    private String username;

    @NotBlank(message = "Name cant be empty")
    @Length(min = 1, max = 15, message = "FirstName length max 15 char")
    private String FirsName;

    @NotBlank(message = "Name cant be empty")
    @Length(min = 1, max = 15, message = "LastName length max 15 char")
    private String lastName;

    @NotBlank(message = "Email cant be empty")
    @Email
    @Column(unique = true, length = 30)
    @Length(min = 4, max = 30)
    private String email;

}
