package com.jbl.api.bangla.qr.tccUtility;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.jbl.api.bangla.qr.enums.CBSResponseStr;
import com.temenos.tocf.tcc.TCCFactory;
import com.temenos.tocf.tcc.TCConnection;
import com.temenos.tocf.tcc.TCRequest;
import com.temenos.tocf.tcc.TCResponse;

@Component
public class TccUtility {

	private final boolean bValidate = false;

	private final String channel; // Channel Name from channel.xml, resolved per active profile

	private final String sCharSet = null;

	private final TCCFactory tcf;

	public TccUtility(@Value("${channel}") String channel) throws IOException {

		this.tcf = TCCFactory.getInstance();

		this.channel = channel;

	}

	/*
	 * 400 = Reachable, but sending the request itself failed
	 * 401 = Cannot establish/ping the TC server - not reachable at all
	 * 402 = Request not valid
	 * 403 = Reachable, but building/handling the request failed
	 * 404 = Blank OFS response
	 * 405 = Invalid company specified during sign-on process
	 * 408 = Security violation during sign-on process
	 */

	public String sendRequest(String sRequest) {
		TCConnection tcConnection;
		try {
			tcConnection = tcf.createTCConnection(channel);
			tcConnection.setMaximumRetryCount(1);
			tcConnection.setRetryInterval(2);
		} catch (Exception e) {
			// server/IP/port not reachable at all - no connection to close
			return "401";
		}

		String sResponse;
		try {
			if (!tcConnection.ping()) {
				return "401";
			}

			TCRequest tcSendRequest;
			if (sCharSet != null) {
				String charsetOFS = new String(sRequest.getBytes(sCharSet));
				tcSendRequest = tcf.createOfsRequest(charsetOFS, bValidate);
			} else {
				tcSendRequest = tcf.createOfsRequest(sRequest, bValidate);
			}

			if (!tcSendRequest.isValid()) {
				sResponse = "402";
			} else {
				TCResponse tcResponse;
				try {
					tcResponse = tcSendRequest.send(tcConnection);
				} catch (Exception sendEx) {
					// reachable, but the send itself failed
					return "400";
				}

				sResponse = tcResponse.getOFSString();

				if (sResponse.length() == 1) {
					sResponse = "404";
				} else if (sResponse.contains(CBSResponseStr.invalidCompanyCodeAssigned.getText())) {
					sResponse = "405";
				} else if (sResponse.contains(CBSResponseStr.cbsCredentialIssue.getText())) {
					sResponse = "408";
				}
			}
		} catch (Exception ex) {
			// reachable, but building/handling the request failed
			sResponse = "403";
		} finally {
			try {
				tcConnection.close();
			} catch (Exception closeEx) {
				// best-effort close, connection already in a failure state
			}
		}

		return sResponse;
	}

}
