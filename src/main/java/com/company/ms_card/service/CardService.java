package com.company.ms_card.service;

import com.company.ms_card.dao.entity.CardEntity;
import com.company.ms_card.dao.repository.CardRepository;
import com.company.ms_card.dto.request.CardRequest;
import com.company.ms_card.enums.ErrorCodeEnum;
import com.company.ms_card.exception.CardNotFoundException;
import com.company.ms_card.mapper.CardMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CardService {

    private final CardRepository cardRepository;
    private final CardMapper cardMapper;

    public Long save(CardRequest cardRequest) {
        CardEntity cardEntity = cardMapper.toEntity(cardRequest);

        cardRepository.save(cardMapper.toEntity(cardRequest));

        return cardEntity.getId();
    }

    public CardEntity getCardById(Long id) {
        return cardRepository.findById(id).orElseThrow(() -> new CardNotFoundException(ErrorCodeEnum.CARD_NOT_FOUND.getMessage()));
    }

    public List<CardEntity> getAllCards() {
        List<CardEntity> cardList = cardRepository.findAll();

        if (cardList.isEmpty()) {
            throw new RuntimeException();
        }

        return cardList;
    }

    public void updateCardById(Long id, CardRequest cardRequest) {
        CardEntity card = cardRepository.findById(id).orElseThrow(() -> new CardNotFoundException(ErrorCodeEnum.CARD_NOT_FOUND.getMessage()));

        cardMapper.updateEntityFromDTO(cardRequest, card);

        cardRepository.save(card);
    }

    public void deleteCardById(Long id) {
        CardEntity card = cardRepository.findById(id).orElseThrow(() -> new CardNotFoundException(ErrorCodeEnum.CARD_NOT_FOUND.getMessage()));
        cardRepository.delete(card);
    }

}
