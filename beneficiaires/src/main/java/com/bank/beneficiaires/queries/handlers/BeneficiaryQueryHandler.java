package com.bank.beneficiaires.queries.handlers;

import com.bank.beneficiaires.queries.entities.Beneficiary;
import com.bank.beneficiaires.queries.queries.GetAllBeneficiariesQuery;
import com.bank.beneficiaires.queries.queries.GetBeneficiariesByPersonTypeQuery;
import com.bank.beneficiaires.queries.queries.GetBeneficiaryByIdQuery;
import com.bank.beneficiaires.queries.queries.GetBeneficiaryByRibQuery;
import com.bank.beneficiaires.queries.repositories.BeneficiaryRepository;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BeneficiaryQueryHandler {

    private final BeneficiaryRepository beneficiaryRepository;

    @QueryHandler
    public List<Beneficiary> handle(GetAllBeneficiariesQuery query) {
        return beneficiaryRepository.findAll();
    }

    @QueryHandler
    public Optional<Beneficiary> handle(GetBeneficiaryByIdQuery query) {
        return beneficiaryRepository.findById(query.id());
    }

    @QueryHandler
    public Optional<Beneficiary> handle(GetBeneficiaryByRibQuery query) {
        return beneficiaryRepository.findFirstByRib(query.rib());
    }

    @QueryHandler
    public List<Beneficiary> handle(GetBeneficiariesByPersonTypeQuery query) {
        return beneficiaryRepository.findByPersonType(query.personType());
    }
}
