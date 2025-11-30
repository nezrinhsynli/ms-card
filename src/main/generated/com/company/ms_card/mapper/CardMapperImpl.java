package com.company.ms_card.mapper;

import com.company.ms_card.dao.entity.CardEntity;
import com.company.ms_card.dto.request.CardRequest;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-30T19:53:58+0400",
    comments = "version: 1.6.3, compiler: javac, environment: Java 17.0.11 (Oracle Corporation)"
)
@Component
public class CardMapperImpl implements CardMapper {

    @Override
    public CardEntity toEntity(CardRequest cardRequest) {
        if ( cardRequest == null ) {
            return null;
        }

        CardEntity.CardEntityBuilder cardEntity = CardEntity.builder();

        cardEntity.cardHolderName( cardRequest.getCardHolderName() );
        cardEntity.cardNumber( cardRequest.getCardNumber() );
        cardEntity.cvv( cardRequest.getCvv() );
        cardEntity.expirationDate( cardRequest.getExpirationDate() );
        cardEntity.balance( cardRequest.getBalance() );

        return cardEntity.build();
    }

    @Override
    public void updateEntityFromDTO(CardRequest cardRequest, CardEntity cardEntity) {
        if ( cardRequest == null ) {
            return;
        }

        cardEntity.setCardHolderName( cardRequest.getCardHolderName() );
        cardEntity.setCardNumber( cardRequest.getCardNumber() );
        cardEntity.setCvv( cardRequest.getCvv() );
        cardEntity.setExpirationDate( cardRequest.getExpirationDate() );
        cardEntity.setBalance( cardRequest.getBalance() );
    }
}
