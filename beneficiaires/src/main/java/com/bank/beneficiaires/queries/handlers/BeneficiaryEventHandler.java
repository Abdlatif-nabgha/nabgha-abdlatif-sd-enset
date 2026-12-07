package com.bank.beneficiaires.queries.handlers;

import com.bank.beneficiaires.events.BeneficiaryCreatedEvent;
import com.bank.beneficiaires.queries.entities.Beneficiary;
import com.bank.beneficiaires.queries.repositories.BeneficiaryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class BeneficiaryEventHandler {

    private final BeneficiaryRepository beneficiaryRepository;

    @EventHandler
    public void on(BeneficiaryCreatedEvent event) {
        log.info("Projection BeneficiaryCreatedEvent received for id={}", event.id());
        Beneficiary beneficiary = Beneficiary.builder()
                .id(event.id())
                .name(event.name())
                .prenom(event.prenom())
                .rib(event.RIB())
                .personType(event.personType())
                .build();
        beneficiaryRepository.save(beneficiary);
    }
}
