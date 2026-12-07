package com.bank.beneficiaires.queries.controllers;

import com.bank.beneficiaires.commands.enums.PersonType;
import com.bank.beneficiaires.queries.entities.Beneficiary;
import com.bank.beneficiaires.queries.queries.GetAllBeneficiariesQuery;
import com.bank.beneficiaires.queries.queries.GetBeneficiariesByPersonTypeQuery;
import com.bank.beneficiaires.queries.queries.GetBeneficiaryByIdQuery;
import com.bank.beneficiaires.queries.queries.GetBeneficiaryByRibQuery;
import lombok.RequiredArgsConstructor;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@RequestMapping("/api/beneficiary-query")
@RequiredArgsConstructor
@Tag(name = "Beneficiary queries", description = "Read beneficiary data")
public class BeneficiaryQueryController {

    private final QueryGateway queryGateway;

    @GetMapping("/all")
    @Operation(summary = "List beneficiaries")
    public CompletableFuture<List<Beneficiary>> getAllBeneficiaries() {
        return queryGateway.query(
                new GetAllBeneficiariesQuery(),
                ResponseTypes.instanceOf(Beneficiary[].class)
        ).thenApply(beneficiaries -> beneficiaries != null ? List.of(beneficiaries) : List.of());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Find beneficiary by ID")
    public CompletableFuture<ResponseEntity<Beneficiary>> getBeneficiaryById(@PathVariable String id) {
        return queryGateway.query(
                new GetBeneficiaryByIdQuery(id),
                ResponseTypes.optionalInstanceOf(Beneficiary.class)
        ).thenApply(this::toResponse);
    }

    @GetMapping("/rib/{rib}")
    @Operation(summary = "Find beneficiary by RIB")
    public CompletableFuture<ResponseEntity<Beneficiary>> getBeneficiaryByRib(@PathVariable String rib) {
        return queryGateway.query(
                new GetBeneficiaryByRibQuery(rib),
                ResponseTypes.optionalInstanceOf(Beneficiary.class)
        ).thenApply(this::toResponse);
    }

    @GetMapping("/type/{personType}")
    @Operation(summary = "List beneficiaries by person type")
    public CompletableFuture<List<Beneficiary>> getBeneficiariesByPersonType(@PathVariable PersonType personType) {
        return queryGateway.query(
                new GetBeneficiariesByPersonTypeQuery(personType),
                ResponseTypes.instanceOf(Beneficiary[].class)
        ).thenApply(beneficiaries -> beneficiaries != null ? List.of(beneficiaries) : List.of());
    }

    private ResponseEntity<Beneficiary> toResponse(Optional<Beneficiary> beneficiary) {
        return beneficiary.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
