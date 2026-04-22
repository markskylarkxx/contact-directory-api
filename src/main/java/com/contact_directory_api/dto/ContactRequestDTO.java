package com.contact_directory_api.dto;


import com.contact_directory_api.model.GroupType;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ContactRequestDTO {

    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;

    @Pattern(regexp = "^\\d{10,15}$", message = "Phone number must contain only digits and be between 10-15 characters")
    private String phoneNumber;

    @NotNull(message = "Group is required")
    private GroupType group;

}
