package site.studybuddy.web.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegistrationData {
    @Size(min=5, message = "The username has to be at least 5 characters long")
    private String username;

    @Email
    @NotBlank(message = "The email cannot be empty")
    private String email;

    @Size(min=10, message = "The password has to be at least 10 characters long")
    private String password;

    private String confirmPassword;
}
