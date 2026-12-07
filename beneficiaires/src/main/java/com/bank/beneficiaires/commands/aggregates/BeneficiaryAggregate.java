package com.bank.beneficiaires.commands.aggregates;

import com.bank.beneficiaires.commands.commands.CreateBeneficiaryCommand;
import com.bank.beneficiaires.commands.enums.PersonType;
import com.bank.beneficiaires.events.BeneficiaryCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class BeneficiaryAggregate {

    @AggregateIdentifier
    private String beneficiaryId;
    private String name;
    private String prenom;
    private String rib;
    private PersonType personType;

    protected BeneficiaryAggregate() {
    }

    @CommandHandler
    public BeneficiaryAggregate(CreateBeneficiaryCommand command) {
        validateCommand(command);

        AggregateLifecycle.apply(new BeneficiaryCreatedEvent(
                command.id(),
                command.name().trim(),
                command.prenom() != null ? command.prenom().trim() : null,
                command.RIB(),
                command.personType()
        ));
    }

    @EventSourcingHandler
    public void on(BeneficiaryCreatedEvent event) {
        this.beneficiaryId = event.id();
        this.name = event.name();
        this.prenom = event.prenom();
        this.rib = event.RIB();
        this.personType = event.personType();
    }

    private void validateCommand(CreateBeneficiaryCommand command) {
        if (isBlank(command.id())) {
            throw new IllegalArgumentException("L'identifiant du bénéficiaire est obligatoire");
        }
        if (command.personType() == null) {
            throw new IllegalArgumentException("Le type de personne est obligatoire (PHYSIQUE ou MORALE)");
        }
        if (isBlank(command.name()) || command.name().trim().length() < 2) {
            throw new IllegalArgumentException("Le nom (ou raison sociale) est obligatoire et doit contenir au moins 2 caractères");
        }
        if (command.personType() == PersonType.PHYSIQUE
                && (isBlank(command.prenom()) || command.prenom().trim().length() < 2)) {
            throw new IllegalArgumentException("Le prénom est obligatoire pour une personne physique (au moins 2 caractères)");
        }
        if (!isValidRib(command.RIB())) {
            throw new IllegalArgumentException("RIB invalide : doit contenir exactement 24 chiffres (" + command.RIB() + ")");
        }
    }

    private boolean isValidRib(String rib) {
        return rib != null && rib.matches("\\d{24}");
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
