package com.company.ms_card.dto.request;

import lombok.*;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CardRequest {

    private String cardHolderName;
    private String cardNumber;
    private String cvv;
    private String expirationDate;
    private BigDecimal balance;
}
