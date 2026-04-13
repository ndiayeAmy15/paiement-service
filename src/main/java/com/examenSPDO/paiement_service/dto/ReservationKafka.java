package com.examenSPDO.paiement_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;

import java.io.Serializable;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservationKafka implements Serializable {

    private static final long serialVersionUID = 1L;
    private Long id;
    private Long roomId;
    private String clientName;
    private String clientEmail;
    //  Accepte le format tableau [2026,5,28]
    @JsonDeserialize(using = LocalDateDeserializer.class)
    private LocalDate checkIn;

    @JsonDeserialize(using = LocalDateDeserializer.class)
    private LocalDate checkOut;
    private String status;
    private Double totalPrice;
}
