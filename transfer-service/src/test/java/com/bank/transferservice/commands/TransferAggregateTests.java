package com.bank.transferservice.commands;

import com.bank.transferservice.commands.aggregates.TransferAggregate;
import com.bank.transferservice.commands.commands.CreateTransferCommand;
import com.bank.transferservice.commands.commands.UpdateTransferStatusCommand;
import com.bank.transferservice.commands.enums.TransferStatus;
import com.bank.transferservice.commands.enums.TransferType;
import com.bank.transferservice.events.TransferCreatedEvent;
import com.bank.transferservice.events.TransferStatusUpdatedEvent;
import org.axonframework.test.aggregate.AggregateTestFixture;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

class TransferAggregateTests {

    private AggregateTestFixture<TransferAggregate> fixture;

    @BeforeEach
    void setUp() {
        fixture = new AggregateTestFixture<>(TransferAggregate.class);
    }

    @Test
    void createsPendingTransferWhenAmountAndSimulatedBalanceAreValid() {
        CreateTransferCommand command = createCommand("150.00");

        fixture.givenNoPriorActivity()
                .when(command)
                .expectSuccessfulHandlerExecution()
                .expectEvents(new TransferCreatedEvent(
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

    @Test
    void rejectsTransferAtOrBelowMinimumAmount() {
        fixture.givenNoPriorActivity()
                .when(createCommand("100.00"))
                .expectException(IllegalArgumentException.class);
    }

    @Test
    void rejectsTransferWhenSimulatedBalanceIsInsufficient() {
        fixture.givenNoPriorActivity()
                .when(createCommand("10000.01"))
                .expectException(IllegalArgumentException.class);
    }

    @Test
    void allowsPendingTransferToBeExecuted() {
        TransferCreatedEvent created = createdEvent();

        fixture.given(created)
                .when(new UpdateTransferStatusCommand(created.id(), TransferStatus.EXECUTED))
                .expectSuccessfulHandlerExecution()
                .expectEvents(new TransferStatusUpdatedEvent(created.id(), TransferStatus.EXECUTED));
    }

    @Test
    void rejectsTransitionFromTerminalStatus() {
        TransferCreatedEvent created = createdEvent();

        fixture.given(
                        created,
                        new TransferStatusUpdatedEvent(created.id(), TransferStatus.EXECUTED)
                )
                .when(new UpdateTransferStatusCommand(created.id(), TransferStatus.CANCELED))
                .expectException(IllegalStateException.class);
    }

    private CreateTransferCommand createCommand(String amount) {
        return new CreateTransferCommand(
                "transfer-1",
                "beneficiary-1",
                "source-rib-1",
                new BigDecimal(amount),
                "Rent payment",
                LocalDateTime.of(2026, 12, 7, 10, 0),
                TransferType.NORMAL
        );
    }

    private TransferCreatedEvent createdEvent() {
        CreateTransferCommand command = createCommand("150.00");
        return new TransferCreatedEvent(
                command.id(),
                command.beneficiaryId(),
                command.sourceRib(),
                command.amount(),
                command.description(),
                command.date(),
                command.type(),
                TransferStatus.PENDING
        );
    }
}
