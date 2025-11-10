package com.riwicode.afg.web.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StudentRequest {

    @NotBlank(message = "the name has required")
    @Size(min = 1, max = 100, message = "The name must be between 1 and 100 characters long.")
    private String name;
    @NotBlank(message = "the email has required")
    @Email(message = "The email does not have a valid format.")
    @Size(min = 1, max = 100, message = "The email must be between 5 and 100 characters long.")
    private String email;
}
