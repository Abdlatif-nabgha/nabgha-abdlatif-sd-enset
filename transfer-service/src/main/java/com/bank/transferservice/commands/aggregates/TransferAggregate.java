package com.bank.transferservice.commands.aggregates;

import com.bank.transferservice.commands.commands.CreateTransferCommand;
import com.bank.transferservice.commands.commands.UpdateTransferStatusCommand;
import com.bank.transferservice.commands.enums.TransferStatus;
import com.bank.transferservice.events.TransferCreatedEvent;
import com.bank.transferservice.events.TransferStatusUpdatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.math.BigDecimal;

@Aggregate
public class TransferAggregate {

    private static final BigDecimal MINIMUM_AMOUNT = new BigDecimal("100.00");
    private static final BigDecimal SIMULATED_ACCOUNT_BALANCE = new BigDecimal("10000.00");

    @AggregateIdentifier
    private String id;

    private TransferStatus status;

    protected TransferAggregate() {
    }

    @CommandHandler
    public TransferAggregate(CreateTransferCommand command) {
        validateCreateCommand(command);
        if (!hasSufficientBalance(command.amount())) {
            throw new IllegalArgumentException("The source account has insufficient funds");
        }

        AggregateLifecycle.apply(new TransferCreatedEvent(
                command.id(),
                command.beneficiaryId(),
                command.sourceRib(),
                command.amount(),
                command.description(),
                command.date(),
                command.type(),
                TransferStatus.PENDING
        ));
    }

    @CommandHandler
    public String handle(UpdateTransferStatusCommand command) {
        if (command.status() == null || !isAllowedTransition(status, command.status())) {
            throw new IllegalStateException(
                    "Cannot change transfer status from " + status + " to " + command.status()
            );
        }

        AggregateLifecycle.apply(new TransferStatusUpdatedEvent(command.id(), command.status()));
        return command.id();
    }

    @EventSourcingHandler
    public void on(TransferCreatedEvent event) {
        id = event.id();
        status = event.status();
    }

    @EventSourcingHandler
    public void on(TransferStatusUpdatedEvent event) {
        status = event.status();
    }

    private void validateCreateCommand(CreateTransferCommand command) {
        if (command.id() == null || command.id().isBlank()
                || command.beneficiaryId() == null || command.beneficiaryId().isBlank()
                || command.sourceRib() == null || command.sourceRib().isBlank()
                || command.description() == null || command.description().isBlank()
                || command.date() == null || command.type() == null) {
            throw new IllegalArgumentException("Transfer details must not be blank or null");
        }
        if (command.amount() == null || command.amount().compareTo(MINIMUM_AMOUNT) <= 0) {
            throw new IllegalArgumentException("Transfer amount must be greater than 100 DH");
        }
    }

    private boolean hasSufficientBalance(BigDecimal amount) {
        return amount.compareTo(SIMULATED_ACCOUNT_BALANCE) <= 0;
    }

    private boolean isAllowedTransition(TransferStatus current, TransferStatus target) {
        return current == TransferStatus.PENDING
                && (target == TransferStatus.EXECUTED
                || target == TransferStatus.REJECTED
                || target == TransferStatus.CANCELED);
    }
}
