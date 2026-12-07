package com.bank.beneficiaires.commands.commands;


import com.bank.beneficiaires.commands.enums.PersonType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record CreateBeneficiaryCommand(
        @TargetAggregateIdentifier String id,
        String name,
        String prenom,
        String RIB,
        PersonType personType
){
}
