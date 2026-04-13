package com.examenSPDO.paiement_service.service.Impl;

import com.examenSPDO.paiement_service.dao.IPaymentRepository;
import com.examenSPDO.paiement_service.dto.Paiement;
import com.examenSPDO.paiement_service.mapping.PaiementMapper;
import com.examenSPDO.paiement_service.service.IPaiementService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;


@Service
@RequiredArgsConstructor
@Slf4j
public class PaiementService implements IPaiementService {
    private final IPaymentRepository iPaymentRepository;
    private final  PaiementMapper paiementMapper;

    @Override
    @Transactional(readOnly = true)
    public List<Paiement> getPayments() {
        log.info("Récupération de tous les paiements");
        return iPaymentRepository.findAll()
                .stream()
                .map(paiementMapper::toPayment)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Paiement getPayment(Long id) {
        log.info("Récupération paiement id={}", id);
        return paiementMapper.toPayment(
                iPaymentRepository.findById(id)
                        .orElseThrow(() -> new EntityNotFoundException(
                                "Paiement introuvable id=" + id))
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<Paiement> getPaymentsByReservation(Long reservationId) {
        log.info("Récupération paiements pour reservation id={}", reservationId);
        return iPaymentRepository.findByReservationId(reservationId)
                .stream()
                .map(paiementMapper::toPayment)
                .collect(Collectors.toList());
    }


}
