package com.bank.beneficiaires.queries.controllers;

import com.bank.beneficiaires.commands.enums.PersonType;
import com.bank.beneficiaires.queries.entities.Beneficiary;
import com.bank.beneficiaires.queries.queries.GetAllBeneficiariesQuery;
import com.bank.beneficiaires.queries.queries.GetBeneficiariesByPersonTypeQuery;
import com.bank.beneficiaires.queries.queries.GetBeneficiaryByIdQuery;
import com.bank.beneficiaires.queries.queries.GetBeneficiaryByRibQuery;
import lombok.RequiredArgsConstructor;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/beneficiary-query")
@RequiredArgsConstructor
public class BeneficiaryQueryController {

    private final QueryGateway queryGateway;

    @GetMapping("/all")
    public CompletableFuture<List<Beneficiary>> getAllBeneficiaries() {
        return queryGateway.query(
                new GetAllBeneficiariesQuery(),
                ResponseTypes.multipleInstancesOf(Beneficiary.class)
        );
    }

    @GetMapping("/{id}")
    public CompletableFuture<ResponseEntity<Beneficiary>> getBeneficiaryById(@PathVariable String id) {
        return queryGateway.query(
                new GetBeneficiaryByIdQuery(id),
                ResponseTypes.instanceOf(Beneficiary.class)
        ).thenApply(beneficiary -> beneficiary != null
                ? ResponseEntity.ok(beneficiary)
                : ResponseEntity.notFound().build());
    }

    @GetMapping("/rib/{rib}")
    public CompletableFuture<ResponseEntity<Beneficiary>> getBeneficiaryByRib(@PathVariable String rib) {
        return queryGateway.query(
                new GetBeneficiaryByRibQuery(rib),
                ResponseTypes.instanceOf(Beneficiary.class)
        ).thenApply(beneficiary -> beneficiary != null
                ? ResponseEntity.ok(beneficiary)
                : ResponseEntity.notFound().build());
    }

    @GetMapping("/type/{personType}")
    public CompletableFuture<List<Beneficiary>> getBeneficiariesByPersonType(@PathVariable PersonType personType) {
        return queryGateway.query(
                new GetBeneficiariesByPersonTypeQuery(personType),
                ResponseTypes.multipleInstancesOf(Beneficiary.class)
        );
    }
}
