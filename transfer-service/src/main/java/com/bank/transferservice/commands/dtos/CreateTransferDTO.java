package com.bank.transferservice.commands.dtos;

import com.bank.transferservice.commands.enums.TransferType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CreateTransferDTO(
        @NotBlank String beneficiaryId,
        @NotBlank String sourceRib,
        @NotNull @DecimalMin(value = "100.00", inclusive = false) BigDecimal amount,
        @NotBlank String description,
        @NotNull TransferType type
) {
}
