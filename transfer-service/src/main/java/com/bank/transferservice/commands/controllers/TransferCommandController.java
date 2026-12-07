package com.bank.transferservice.commands.controllers;

import com.bank.transferservice.commands.commands.CreateTransferCommand;
import com.bank.transferservice.commands.commands.UpdateTransferStatusCommand;
import com.bank.transferservice.commands.dtos.CreateTransferDTO;
import com.bank.transferservice.commands.dtos.UpdateTransferStatusDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/transfers")
@RequiredArgsConstructor
public class TransferCommandController {

    private final CommandGateway commandGateway;

    @PostMapping
    public CompletableFuture<String> createTransfer(@Valid @RequestBody CreateTransferDTO transfer) {
        String id = UUID.randomUUID().toString();
        CreateTransferCommand command = new CreateTransferCommand(
                id,
                transfer.beneficiaryId(),
                transfer.sourceRib(),
                transfer.amount(),
                transfer.description(),
                LocalDateTime.now(),
                transfer.type()
        );
        return commandGateway.send(command).thenApply(ignored -> id);
    }

    @PatchMapping("/{id}/status")
    public CompletableFuture<String> updateTransferStatus(
            @PathVariable String id,
            @Valid @RequestBody UpdateTransferStatusDTO update
    ) {
        UpdateTransferStatusCommand command = new UpdateTransferStatusCommand(id, update.status());
        return commandGateway.send(command).thenApply(ignored -> id);
    }
}
