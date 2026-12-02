package com.jbl.api.bangla.qr.custom.helper;

import com.jbl.api.bangla.qr.constants.BanglaQrAccountConstants;
import com.jbl.api.bangla.qr.constants.OfsSources;
import com.jbl.api.bangla.qr.model.dto.BanglaQrFtReq;

public class OFSMessageGenerator {

    public String banglaQrFTOfsGenerator(BanglaQrFtReq ftReq){


        String requestOfs = String.format(OfsSources.banglaQrFtOfsReq, 
          ftReq.txRefNum(), // unique id  
          ftReq.qrTxType().equals("ON-US")?BanglaQrAccountConstants.ON_US:BanglaQrAccountConstants.OFF_US,
          ftReq.creditAccountNo(),
          ftReq.amount(),
          ftReq.fiName().replace('-', ' ')+"-"+ftReq.rrnCode()+"-"+ftReq.qrTxType().replace('-', ' '),
          ftReq.fiName().replace('-', ' ')+"-"+ftReq.rrnCode()+"-"+ftReq.qrTxType().replace('-', ' ')
        );

        return requestOfs;
    }

    public String banglaQrFtEnqOfsGenerator(String uniqueId){
        String requestOfs = String.format(OfsSources.banglaQrFtEnq, 
            uniqueId
        );
        return requestOfs;
    }
    
    
}
