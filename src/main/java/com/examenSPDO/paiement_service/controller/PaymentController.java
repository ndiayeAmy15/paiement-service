package com.examenSPDO.paiement_service.controller;

import com.examenSPDO.paiement_service.dto.Paiement;
import com.examenSPDO.paiement_service.service.Impl.PaiementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final PaiementService paiementService;

    @GetMapping
    public ResponseEntity<List<Paiement>> getAll() {
        return new ResponseEntity<>(paiementService.getPayments(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Paiement> getOne(@PathVariable Long id) {
        return new ResponseEntity<>(paiementService.getPayment(id), HttpStatus.OK);
    }

    @GetMapping("/reservation/{reservationId}")
    public ResponseEntity<List<Paiement>> getByReservation(@PathVariable Long reservationId) {
        return new ResponseEntity<>(
                paiementService.getPaymentsByReservation(reservationId),
                HttpStatus.OK
        );
    }
    
}
