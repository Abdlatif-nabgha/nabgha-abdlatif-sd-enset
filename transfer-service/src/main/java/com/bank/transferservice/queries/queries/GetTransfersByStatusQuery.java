package com.bank.transferservice.queries.queries;

import com.bank.transferservice.commands.enums.TransferStatus;

public record GetTransfersByStatusQuery(TransferStatus status) {
}
