package com.bank.transferservice.queries.repositories;

import com.bank.transferservice.commands.enums.TransferStatus;
import com.bank.transferservice.queries.entities.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransferRepository extends JpaRepository<Transfer, String> {

    List<Transfer> findByBeneficiaryId(String beneficiaryId);

    List<Transfer> findByStatus(TransferStatus status);
}
