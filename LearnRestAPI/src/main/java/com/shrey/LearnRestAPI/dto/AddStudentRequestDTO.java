package com.shrey.LearnRestAPI.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddStudentRequestDTO {
    @NotBlank(message = "Name is required.")
    @Size(min = 2, max = 30, message = "Name should be of length between 2 and 30")
    private String name;

    @Email
    @NotBlank(message = "Email is required.")
    private String email;
}




