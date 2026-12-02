package com.jbl.api.bangla.qr.common.model;

import java.sql.Timestamp;
import java.time.Instant;

import org.springframework.http.HttpStatus;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CardInfoNotFound {

    private HttpStatus status;
    private String message;
    private int responseCode;
    private boolean isValid;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+06")
    private Timestamp timestamp = Timestamp.from(Instant.now());

    public CardInfoNotFound( String message, int responseCode, boolean isValid) {
        this.message = message;
        this.responseCode = responseCode;
        this.isValid = isValid;
    }

    public CardInfoNotFound(HttpStatus status, String message, int responseCode, boolean isValid) {
        this.status = status;
        this.message = message;
        this.responseCode = responseCode;
        this.isValid = isValid;
    }

}
