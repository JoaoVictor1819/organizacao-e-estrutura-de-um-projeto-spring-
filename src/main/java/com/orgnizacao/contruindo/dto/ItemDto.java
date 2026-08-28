package com.orgnizacao.contruindo.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ItemDto(

        @Size(min = 3, max = 25, message = "Invalid Name!")
        @NotBlank(message = "Name cannot be null and cannot be empty.")
        String name,


        @DecimalMin(value = "1.00", message = "Invalid Price!")
        @Positive
        @NotBlank(message = "Price cannot be null and cannot be empty.")
        BigDecimal price,


        @Size(max = 70, min = 20, message = "Invalid Description!")
        @NotBlank(message = "Description cannot be null and cannot be empty.")
        String description) {
}
