package com.examenSPDO.paiement_service.mapping;

import com.examenSPDO.paiement_service.dto.Paiement;
import com.examenSPDO.paiement_service.entities.PaiementEntity;
import org.springframework.web.bind.annotation.Mapping;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PaiementMapper {
    Paiement toPayment(PaiementEntity entity);
    PaiementEntity fromPayment(Paiement payment);
}
