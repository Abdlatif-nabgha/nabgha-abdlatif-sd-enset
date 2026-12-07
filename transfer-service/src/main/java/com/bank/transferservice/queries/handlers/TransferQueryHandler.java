package com.bank.transferservice.queries.handlers;

import com.bank.transferservice.commands.enums.TransferStatus;
import com.bank.transferservice.queries.entities.Transfer;
import com.bank.transferservice.queries.queries.GetAllTransfersQuery;
import com.bank.transferservice.queries.queries.GetTransferByIdQuery;
import com.bank.transferservice.queries.queries.GetTransfersByBeneficiaryQuery;
import com.bank.transferservice.queries.queries.GetTransfersByStatusQuery;
import com.bank.transferservice.queries.repositories.TransferRepository;
import lombok.RequiredArgsConstructor;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TransferQueryHandler {

    private final TransferRepository transferRepository;

    @QueryHandler
    public Transfer[] handle(GetAllTransfersQuery query) {
        return transferRepository.findAll().toArray(Transfer[]::new);
    }

    @QueryHandler
    public Optional<Transfer> handle(GetTransferByIdQuery query) {
        return transferRepository.findById(query.id());
    }

    @QueryHandler
    public Transfer[] handle(GetTransfersByBeneficiaryQuery query) {
        return transferRepository.findByBeneficiaryId(query.beneficiaryId()).toArray(Transfer[]::new);
    }

    @QueryHandler
    public Transfer[] handle(GetTransfersByStatusQuery query) {
        TransferStatus status = query.status();
        return transferRepository.findByStatus(status).toArray(Transfer[]::new);
    }
}
