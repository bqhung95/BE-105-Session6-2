package com.example.accountservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CreateAccountRequest {
    @NotBlank(message = "Tên chủ tài khoản không được để trống")
    private String ownerName;

    @NotNull(message = "Số dư ban đầu không được để trống")
    @PositiveOrZero(message = "Số dư ban đầu không được âm")
    private BigDecimal initialBalance;

    // getters / setters
}
