package com.bank.beneficiaires.commands.controllers;

import com.bank.beneficiaires.commands.commands.CreateBeneficiaryCommand;
import com.bank.beneficiaires.commands.dtos.CreateBeneficiaryDTO;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/beneficiary-command")
@RequiredArgsConstructor
public class BeneficiaryController {

    private final CommandGateway commandGateway;

    @PostMapping("/create")
    public CompletableFuture<String> createBeneficiaryCommand(@RequestBody CreateBeneficiaryDTO beneficiaryDTO) {
        return commandGateway.send(new CreateBeneficiaryCommand(
                UUID.randomUUID().toString(),
                beneficiaryDTO.name(),
                beneficiaryDTO.prenom(),
                beneficiaryDTO.rib(),
                beneficiaryDTO.type()
        ));
    }
}
