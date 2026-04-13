package com.examenSPDO.paiement_service.dao;

import com.examenSPDO.paiement_service.entities.PaiementEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface IPaymentRepository extends JpaRepository<PaiementEntity, Long> {
    List<PaiementEntity> findByReservationId(Long reservationId);
    Optional<PaiementEntity> findByClientName(String clientName);
}
