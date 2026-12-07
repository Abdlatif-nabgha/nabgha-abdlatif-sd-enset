package com.bank.transferservice.queries.handlers;

import com.bank.transferservice.commands.enums.TransferStatus;
import com.bank.transferservice.queries.entities.Transfer;
import com.bank.transferservice.queries.repositories.TransferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransferMcpTools {

    private final TransferRepository transferRepository;

    @McpTool(name = "list_transfers", description = "List all bank transfers")
    public Transfer[] listTransfers() {
        return transferRepository.findAll().toArray(Transfer[]::new);
    }

    @McpTool(name = "find_transfer_by_id", description = "Find a bank transfer by its ID")
    public Transfer findTransferById(
            @McpToolParam(description = "The transfer ID") String id
    ) {
        return transferRepository.findById(id).orElse(null);
    }

    @McpTool(name = "list_transfers_by_beneficiary", description = "List transfers for a beneficiary")
    public Transfer[] listTransfersByBeneficiary(
            @McpToolParam(description = "The beneficiary ID") String beneficiaryId
    ) {
        return transferRepository.findByBeneficiaryId(beneficiaryId).toArray(Transfer[]::new);
    }

    @McpTool(name = "list_transfers_by_status", description = "List transfers by status")
    public Transfer[] listTransfersByStatus(
            @McpToolParam(description = "Transfer status: PENDING, EXECUTED, REJECTED, or CANCELED")
            TransferStatus status
    ) {
        return transferRepository.findByStatus(status).toArray(Transfer[]::new);
    }
}
