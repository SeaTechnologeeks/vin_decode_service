package com.AntiCarTheft.vin_decode.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(value ="decode_vin")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class decode_vin {

    @Id
    private String vinNumber;
    private String region;
    private  String manufacturer;
    private  String serialNumber;
    private String country;
    private String year;




}
