package com.examenSPDO.paiement_service.service;

import com.examenSPDO.paiement_service.dto.Paiement;

import java.util.List;

public interface IPaiementService {

    List<Paiement> getPayments();
    Paiement getPayment(Long id);
    List<Paiement> getPaymentsByReservation(Long reservationId);
}
