package com.bank.transferservice.commands.commands;

import com.bank.transferservice.commands.enums.TransferStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record UpdateTransferStatusCommand(
        @TargetAggregateIdentifier String id,
        TransferStatus status
) {
}
