package com.company.ms_card.controller;

import com.company.ms_card.dao.entity.CardEntity;
import com.company.ms_card.dto.request.CardRequest;
import com.company.ms_card.service.CardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/cards")
public class CardController {

    private final CardService cardService;

    @PostMapping
    public Long createCard(@RequestBody CardRequest cardRequest) {
        return cardService.save(cardRequest);
    }

    @GetMapping("/{id}")
    public CardEntity getCardById(@PathVariable Long id){
        return cardService.getCardById(id);
    }

    @GetMapping
    public List<CardEntity> getAllCards() {
        return cardService.getAllCards();
    }

    @PutMapping("/{id}")
    public void updateCardById(@PathVariable Long id, @RequestBody CardRequest cardRequest) {
        cardService.updateCardById(id, cardRequest);
    }

    @DeleteMapping("/{id}")
    public void deleteCardById(@PathVariable Long id) {
        cardService.deleteCardById(id);
    }

}
