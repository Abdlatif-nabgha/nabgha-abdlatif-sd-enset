package com.bank.beneficiaires.queries.mcp;

import com.bank.beneficiaires.commands.enums.PersonType;
import com.bank.beneficiaires.queries.entities.Beneficiary;
import com.bank.beneficiaires.queries.queries.GetAllBeneficiariesQuery;
import com.bank.beneficiaires.queries.queries.GetBeneficiariesByPersonTypeQuery;
import com.bank.beneficiaires.queries.queries.GetBeneficiaryByIdQuery;
import com.bank.beneficiaires.queries.queries.GetBeneficiaryByRibQuery;
import lombok.RequiredArgsConstructor;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BeneficiaryMcpTools {

    private final QueryGateway queryGateway;

    @McpTool(
            name = "get_all_beneficiaries",
            description = "Retrieve all bank beneficiaries / customers with their id, last name, first name (prenom), RIB, and person type (PHYSIQUE or MORALE)."
    )
    public List<Beneficiary> getAllBeneficiaries() {
        Beneficiary[] beneficiaries = queryGateway.query(
                new GetAllBeneficiariesQuery(),
                ResponseTypes.instanceOf(Beneficiary[].class)
        ).join();
        return beneficiaries != null ? List.of(beneficiaries) : List.of();
    }

    @McpTool(
            name = "get_beneficiary_by_id",
            description = "Find a single bank beneficiary / customer by their unique identifier."
    )
    public Beneficiary getBeneficiaryById(
            @McpToolParam(description = "Unique ID of the beneficiary") String id
    ) {
        return queryGateway.query(
                new GetBeneficiaryByIdQuery(id),
                ResponseTypes.optionalInstanceOf(Beneficiary.class)
        ).join().orElse(null);
    }

    @McpTool(
            name = "get_beneficiary_by_rib",
            description = "Find a single bank beneficiary / customer by their 24-digit bank RIB."
    )
    public Beneficiary getBeneficiaryByRib(
            @McpToolParam(description = "24-digit bank RIB of the beneficiary") String rib
    ) {
        return queryGateway.query(
                new GetBeneficiaryByRibQuery(rib),
                ResponseTypes.optionalInstanceOf(Beneficiary.class)
        ).join().orElse(null);
    }

    @McpTool(
            name = "get_beneficiaries_by_person_type",
            description = "List bank beneficiaries / customers filtered by person type: PHYSIQUE (individual) or MORALE (company)."
    )
    public List<Beneficiary> getBeneficiariesByPersonType(
            @McpToolParam(description = "Person type: PHYSIQUE or MORALE") PersonType personType
    ) {
        Beneficiary[] beneficiaries = queryGateway.query(
                new GetBeneficiariesByPersonTypeQuery(personType),
                ResponseTypes.instanceOf(Beneficiary[].class)
        ).join();
        return beneficiaries != null ? List.of(beneficiaries) : List.of();
    }
}
