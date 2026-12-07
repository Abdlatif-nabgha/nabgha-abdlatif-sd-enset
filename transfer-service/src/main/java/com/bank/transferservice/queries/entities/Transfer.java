package com.bank.transferservice.queries.entities;

import com.bank.transferservice.commands.enums.TransferStatus;
import com.bank.transferservice.commands.enums.TransferType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transfers")
@Getter
@NoArgsConstructor
public class Transfer {

    @Id
    private String id;

    @Column(nullable = false)
    private String beneficiaryId;

    @Column(nullable = false, length = 24)
    private String sourceRib;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private LocalDateTime transferDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransferType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransferStatus status;

    @Version
    private long version;

    public Transfer(
            String id,
            String beneficiaryId,
            String sourceRib,
            BigDecimal amount,
            String description,
            LocalDateTime transferDate,
            TransferType type,
            TransferStatus status
    ) {
        this.id = id;
        this.beneficiaryId = beneficiaryId;
        this.sourceRib = sourceRib;
        this.amount = amount;
        this.description = description;
        this.transferDate = transferDate;
        this.type = type;
        this.status = status;
    }

    public void updateStatus(TransferStatus status) {
        this.status = status;
    }
}
