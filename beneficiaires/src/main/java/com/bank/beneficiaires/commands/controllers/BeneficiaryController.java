package com.bank.beneficiaires.commands.controllers;

import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/beneficiary-command")
@RequiredArgsConstructor
public class BeneficiaryController {

    private final CommandGateway commandGateway;
    private final EventStore eventStore;

    @PostMapping("/create")
    public CompletableFuture<String> createCustomerCommand(@RequestBody CreateBeneficiaryDTO beneficiaryDTO) {
        CompletableFuture<String> res = commandGateway.send(new CreateBeneficiaryCommand(
                UUID.randomUUID().toString(),
                customerDTO.name(),
                customerDTO.adresse(),
                customerDTO.email(),
                customerDTO.tel()
        ));
        return res;
    }
}
