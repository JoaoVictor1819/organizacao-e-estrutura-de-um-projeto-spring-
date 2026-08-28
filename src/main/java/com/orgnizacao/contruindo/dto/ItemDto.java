package com.orgnizacao.contruindo.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ItemDto(

        @Size(min = 3, max = 25, message = "Invalid Name!")
        @NotNull(message = "Value cannot be null.")
        String name,


        @DecimalMin(value = "1.00", message = "Invalid Price!")
        @Positive
        @NotNull(message = "Value cannot be null.")
        BigDecimal price,


        @Size(max = 70, min = 20, message = "Invalid Description!")
        @NotNull(message = "Value cannot be null.")
        String description) {
}
