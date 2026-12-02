package com.jbl.api.bangla.qr.constants;

import org.springframework.http.HttpStatus;

import com.jbl.api.bangla.qr.common.model.JwtErrorResponse;
import com.jbl.api.bangla.qr.enums.ResponseStatus;


public class JwtErrorsCBS {

	public static JwtErrorResponse getCbsJwtError(String responseData) {
		JwtErrorResponse jwtErrorResponse;
		switch (responseData) {
		case "401":
			jwtErrorResponse = new JwtErrorResponse(HttpStatus.OK, ResponseStatus.FIVEZ3.getText(),
					ResponseStatus.FIVEZ3.getValue());
			break;
		case "402":
			jwtErrorResponse = new JwtErrorResponse(HttpStatus.OK, ResponseStatus.FIVEZ2.getText(),
					ResponseStatus.FIVEZ2.getValue());
			break;
		case "400":
		case "403":
			jwtErrorResponse = new JwtErrorResponse(HttpStatus.OK, ResponseStatus.FIVEZ5.getText(),
					ResponseStatus.FIVEZ5.getValue());
			break;
		case "404":
			jwtErrorResponse = new JwtErrorResponse(HttpStatus.OK, ResponseStatus.FIVEZ4.getText(),
					ResponseStatus.FIVEZ4.getValue());
			break;
		case "405":
			jwtErrorResponse = new JwtErrorResponse(HttpStatus.OK, ResponseStatus.FIVEZ7.getText(),
					ResponseStatus.FIVEZ7.getValue());
			break;
		case "408":
			jwtErrorResponse = new JwtErrorResponse(HttpStatus.OK, ResponseStatus.FIVEZ8.getText(),
					ResponseStatus.FIVEZ8.getValue());
			break;
		default:
			jwtErrorResponse = new JwtErrorResponse(HttpStatus.OK, ResponseStatus.FIVEZ99.getText(),
					ResponseStatus.FIVEZ99.getValue());
		}
		return jwtErrorResponse;

	}

	/**
	 * Single place every CBS caller checks a TccUtility.sendRequest result against -
	 * returns the unified comm-error response if responseData is one of the sentinel
	 * codes above, or null if it's real CBS/OFS data to be parsed normally.
	 */
	public static JwtErrorResponse getCommError(String responseData) {
		if (responseData == null || !(responseData.startsWith("40") || responseData.equals("499"))) {
			return null;
		}
		return getCbsJwtError(responseData);
	}

}
