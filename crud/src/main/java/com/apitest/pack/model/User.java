package com.apitest.pack.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "user")
@Getter 
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Name cannot be null")
    @Size(min = 2, max = 50, message = "Name must be 2–50 characters long")
    @Column(nullable = false)
    private String name;

    private String email;

    //@NotNull(message = "Phone cannot be null")
   // @Size(min = 10, max = 10, message = "Phone should be 10 digits")
    @NotNull
    @Column(name = "phoneno", nullable = false)  // <-- map exactly to DB column
    private Long phoneNo;

    @Column(name = "job_role")
    private String jobRole;

    private String role;
}
