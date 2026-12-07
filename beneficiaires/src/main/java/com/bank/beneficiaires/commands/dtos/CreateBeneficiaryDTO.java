package com.bank.beneficiaires.commands.dtos;


import com.bank.beneficiaires.commands.enums.PersonType;

public record CreateBeneficiaryDTO(
        String name,
        String prenom,
        String rib,
        PersonType type
) {}
