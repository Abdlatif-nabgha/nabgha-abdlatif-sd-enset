package com.bank.beneficiaires.queries.queries;

import com.bank.beneficiaires.commands.enums.PersonType;

public record GetBeneficiariesByPersonTypeQuery(PersonType personType) {
}
