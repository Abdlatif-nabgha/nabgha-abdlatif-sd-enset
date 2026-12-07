package com.bank.beneficiaires.commands.aggregates;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@AllArgsConstructor
@NoArgsConstructor
public class BeneficiairyAggregate {

    @AggregateIdentifier
    private String beneficiaryId;


}
