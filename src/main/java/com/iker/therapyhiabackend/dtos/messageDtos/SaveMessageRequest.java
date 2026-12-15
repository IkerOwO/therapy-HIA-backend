package com.iker.therapyhiabackend.dtos.messageDtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SaveMessageRequest {
    @NotBlank
    private String message;
}
