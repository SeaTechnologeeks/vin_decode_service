package com.AntiCarTheft.vin_decode.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class vinResponse {

    private String vinNumber;
    private String region;
    private  String manufacturer;
    private  String serialNumber;
    private String country;
    private String year;
    private String imageUrl;
}
