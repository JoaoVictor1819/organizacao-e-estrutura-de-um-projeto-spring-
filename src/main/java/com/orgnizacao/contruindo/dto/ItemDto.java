package com.orgnizacao.contruindo.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ItemDto(

        @Size(min = 3, max = 25, message = "Invalid Name!")
        @NotBlank(message = "Name cannot be null and cannot be empty.")
        String name,

        @NotNull(message = "Price cannot be null and cannot be empty.")
        @DecimalMin(value = "00.1", message = "Invalid Price!")
        @Positive
        BigDecimal price,


        @Size(max = 70, min = 20, message = "Invalid Description!")
        @NotBlank(message = "Description cannot be null and cannot be empty.")
        String description) {
}
