package com.example.dto;

import com.example.payload.StartsWithAMIT;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class UserDto {
    private Long id;
    @NotEmpty(message = "kelane firstname must be supplied!!!!!")
    @StartsWithAMIT(message = "this is my annotation to stop name which does not with AMIT")
    private String firstName;
    @NotEmpty(message = "ata-kelane lastname must be supplied!!!!!")
    private String lastName;
    @NotEmpty(message = "udgandu email must be supplied!!!!!")
    @Email(message = "It seems U don't know what is EMAIL!!!!!")
    private String email;
}
