package com.bank.beneficiaires.queries.repositories;

import com.bank.beneficiaires.commands.enums.PersonType;
import com.bank.beneficiaires.queries.entities.Beneficiary;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BeneficiaryRepository extends JpaRepository<Beneficiary, String> {

    Optional<Beneficiary> findFirstByRib(String rib);

    List<Beneficiary> findByPersonType(PersonType personType);
}
