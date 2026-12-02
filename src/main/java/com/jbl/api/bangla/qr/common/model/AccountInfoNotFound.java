package com.jbl.api.bangla.qr.common.model;

import java.sql.Timestamp;
import java.time.Instant;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AccountInfoNotFound {

	private String message;
	private int responseCode;
	private boolean isValid;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+06")
	private Timestamp timestamp = Timestamp.from(Instant.now());

	public AccountInfoNotFound(String message, int responseCode, boolean isValid) {
		this.message = message;
		this.responseCode = responseCode;
		this.isValid = isValid;
	}
}
