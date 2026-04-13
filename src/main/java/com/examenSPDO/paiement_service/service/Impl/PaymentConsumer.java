package com.examenSPDO.paiement_service.service.Impl;

import com.examenSPDO.paiement_service.dao.IPaymentRepository;
import com.examenSPDO.paiement_service.dto.Paiement;
import com.examenSPDO.paiement_service.dto.ReservationKafka;
import com.examenSPDO.paiement_service.entities.PaiementEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.kafka.annotation.KafkaListener;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentConsumer {
    private final IPaymentRepository paiementRepository;

    @KafkaListener(
            topics = "${kafka.topic}",
            groupId = "payment-group"
    )
    public void processPayment(ReservationKafka reservation){
        log.info("Message recu de Kafka : reservation id={}", reservation.getId());
        log.info("Client : {}, Montant : {}", reservation.getClientName(), reservation.getTotalPrice());
        try{
            PaiementEntity paiement = new PaiementEntity();
            paiement.setClientName(reservation.getClientName());
            paiement.setReservationId(reservation.getId());
            paiement.setClientEmail(reservation.getClientEmail());
            paiement.setAmount(reservation.getTotalPrice());
            paiement.setStatus("SUCCESS");
            paiement.setPaymentDate(LocalDateTime.now());
            paiementRepository.save(paiement);
            log.info("Paiement traite avec succes pour reservation id={}", reservation.getId());
        } catch (Exception e) {
            log.error("Erreur traitement paiement pour reservation id={} : {}",
                    reservation.getId(), e.getMessage());
        }
    }


}
