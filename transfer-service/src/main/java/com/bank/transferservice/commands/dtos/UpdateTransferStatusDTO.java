package com.bank.transferservice.commands.dtos;

import com.bank.transferservice.commands.enums.TransferStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateTransferStatusDTO(@NotNull TransferStatus status) {
}
