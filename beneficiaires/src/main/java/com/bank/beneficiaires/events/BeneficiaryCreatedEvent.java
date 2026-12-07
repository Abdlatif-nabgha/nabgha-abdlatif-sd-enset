package com.bank.beneficiaires.events;


import com.bank.beneficiaires.commands.enums.PersonType;

public record BeneficiaryCreatedEvent(
        String id,
        String name,
        String prenom,
        String RIB,
        PersonType personType
) {
}
