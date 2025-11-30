package com.company.ms_card.enums;

import lombok.Getter;


@Getter
public enum ErrorCodeEnum {

    CARD_NOT_FOUND("Card Not Found.");

    private final String message;

    ErrorCodeEnum(String message) {
        this.message = message;
    }
}
