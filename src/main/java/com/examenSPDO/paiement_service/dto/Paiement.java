package com.examenSPDO.paiement_service.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Paiement implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long id;
    @NotNull(message = "L'id de la reservation ne doit pas être null")
    private Long reservationId;
    @NotNull(message = "Le nom du client ne doit pas être null")
    private String clientName;
    private String clientEmail;
    @NotNull(message = "Le montant  ne doit pas être null")
    private Double amount;

    private String status;
    @NotNull(message = "La date de paiement ne doit pas être null")
    private LocalDateTime paymentDate;
}
