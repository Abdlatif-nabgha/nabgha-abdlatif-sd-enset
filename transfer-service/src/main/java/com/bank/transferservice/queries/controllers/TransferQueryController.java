package com.bank.transferservice.queries.controllers;

import com.bank.transferservice.commands.enums.TransferStatus;
import com.bank.transferservice.queries.entities.Transfer;
import com.bank.transferservice.queries.queries.GetAllTransfersQuery;
import com.bank.transferservice.queries.queries.GetTransferByIdQuery;
import com.bank.transferservice.queries.queries.GetTransfersByBeneficiaryQuery;
import com.bank.transferservice.queries.queries.GetTransfersByStatusQuery;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/transfers")
@RequiredArgsConstructor
@Tag(name = "Transfer queries", description = "Read transfer data")
public class TransferQueryController {

    private final QueryGateway queryGateway;

    @GetMapping
    @Operation(summary = "List all transfers")
    public CompletableFuture<List<Transfer>> getAllTransfers() {
        return queryGateway.query(
                new GetAllTransfersQuery(),
                ResponseTypes.instanceOf(Transfer[].class)
        ).thenApply(this::asList);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Find a transfer by ID")
    public CompletableFuture<ResponseEntity<Transfer>> getTransferById(@PathVariable String id) {
        return queryGateway.query(
                new GetTransferByIdQuery(id),
                ResponseTypes.optionalInstanceOf(Transfer.class)
        ).thenApply(this::toResponse);
    }

    @GetMapping("/beneficiary/{beneficiaryId}")
    @Operation(summary = "List transfers for a beneficiary")
    public CompletableFuture<List<Transfer>> getTransfersByBeneficiary(@PathVariable String beneficiaryId) {
        return queryGateway.query(
                new GetTransfersByBeneficiaryQuery(beneficiaryId),
                ResponseTypes.instanceOf(Transfer[].class)
        ).thenApply(this::asList);
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "List transfers by status")
    public CompletableFuture<List<Transfer>> getTransfersByStatus(@PathVariable TransferStatus status) {
        return queryGateway.query(
                new GetTransfersByStatusQuery(status),
                ResponseTypes.instanceOf(Transfer[].class)
        ).thenApply(this::asList);
    }

    private List<Transfer> asList(Transfer[] transfers) {
        return transfers == null ? List.of() : List.of(transfers);
    }

    private ResponseEntity<Transfer> toResponse(Optional<Transfer> transfer) {
        return transfer.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
