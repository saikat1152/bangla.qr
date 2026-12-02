package com.jbl.api.bangla.qr.common.model;

import java.sql.Timestamp;
import java.time.Instant;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CustomerDetailsBanglaQr {

    private String message;
    private int responseCode;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+06")
    private Timestamp timestamp = Timestamp.from(Instant.now());

    private String name;
    private String cellPhone;
    private String nationalId;
    private String dateOfBirth;
    private String gender;
    private String fatherName;
    private String motherName;
    private String presentAddress;
    private String presentDivision;
    private String presentDistrict;
    private String presentUpazila;
    private String presentPostCode;
    private String presentCountry;
    private String permanentAddress;
    private String permanentDivision;
    private String permanentDistrict;
    private String permanentUpazila;
    private String permanentPostOffice;
    private String permanentCountry;
    private String coCode;
    
    private String ofsRequest;
    private String ofsResponse;
}
