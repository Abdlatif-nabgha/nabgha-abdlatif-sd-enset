package com.bank.transferservice.queries.handlers;

import com.bank.transferservice.events.TransferCreatedEvent;
import com.bank.transferservice.events.TransferStatusUpdatedEvent;
import com.bank.transferservice.queries.entities.Transfer;
import com.bank.transferservice.queries.repositories.TransferRepository;
import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TransferEventHandler {

    private final TransferRepository transferRepository;

    @EventHandler
    @Transactional
    public void on(TransferCreatedEvent event) {
        transferRepository.save(new Transfer(
                event.id(),
                event.beneficiaryId(),
                event.sourceRib(),
                event.amount(),
                event.description(),
                event.date(),
                event.type(),
                event.status()
        ));
    }

    @EventHandler
    @Transactional
    public void on(TransferStatusUpdatedEvent event) {
        Transfer transfer = transferRepository.findById(event.id())
                .orElseThrow(() -> new IllegalStateException(
                        "Cannot update status for unknown transfer " + event.id()
                ));
        transfer.updateStatus(event.status());
        transferRepository.save(transfer);
    }
}
