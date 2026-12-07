package com.bank.beneficiaires.commands.aggregates;

import com.bank.beneficiaires.commands.commands.CreateBeneficiaryCommand;
import com.bank.beneficiaires.events.BeneficiaryCreatedEvent;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@AllArgsConstructor
@NoArgsConstructor
public class BeneficiairyAggregate {

    @AggregateIdentifier
    private String beneficiaryId;

    @CommandHandler
    public BeneficiairyAggregate(CreateBeneficiaryCommand command) {
        AggregateLifecycle.apply(new BeneficiaryCreatedEvent(
                command.id(),
                command.name(),
                command.prenom(),
                command.RIB(),
                command.personType()
        ));
    }

    @EventSourcingHandler
    public void on(BeneficiaryCreatedEvent event) {
        beneficiaryId = event.id();
    }
}
