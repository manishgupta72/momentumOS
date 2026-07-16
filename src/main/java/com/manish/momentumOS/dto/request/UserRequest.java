package com.manish.momentumOS.dto.request;

import com.manish.momentumOS.enums.Role;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRequest {

    @NotBlank(message = "Name is required")
    @Size(min = 3 , message = "Name is minimum 3 characters")
    private String name;
    @Email(message = "Invalid email format")
    @NotBlank(message = "Email id is required")
    private String email;
    @Size(min = 6 , max = 20)
    @NotBlank(message = "Password is required")
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role = Role.USER;

    @Column(nullable = false)
    private Boolean enabled=true;
}
