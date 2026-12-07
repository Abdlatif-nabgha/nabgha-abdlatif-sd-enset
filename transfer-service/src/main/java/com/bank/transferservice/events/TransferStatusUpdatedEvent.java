package com.bank.transferservice.events;

import com.bank.transferservice.commands.enums.TransferStatus;

public record TransferStatusUpdatedEvent(String id, TransferStatus status) {
}
