package com.bank.transferservice.events;

import com.bank.transferservice.commands.enums.TransferStatus;
import com.bank.transferservice.commands.enums.TransferType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransferCreatedEvent(
        String id,
        String beneficiaryId,
        String sourceRib,
        BigDecimal amount,
        String description,
        LocalDateTime date,
        TransferType type,
        TransferStatus status
) {
}
