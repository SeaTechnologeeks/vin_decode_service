package com.AntiCarTheft.vin_decode.services;


import java.util.HashMap;

import java.util.Map;

public class vinDecoder {
String vinNumber;
public vinDecoder (String vin){
    vinNumber = vin;
}
    private static final int[] WEIGHTS = {8, 7, 6, 5, 4, 3, 2, 10, 0, 9, 8, 7, 6, 5, 4, 3, 2};
    private static final String ALLOWED_CHARS = "0123456789.ABCDEFGH..JKLMN.P.R..STUVWXYZ";
    private static final Map<Character, Integer> TRANSLITERATION = new HashMap<>();

    static {
        TRANSLITERATION.put('A', 1);
        TRANSLITERATION.put('B', 2);
        TRANSLITERATION.put('C', 3);
        TRANSLITERATION.put('D', 4);
        TRANSLITERATION.put('E', 5);
        TRANSLITERATION.put('F', 6);
        TRANSLITERATION.put('G', 7);
        TRANSLITERATION.put('H', 8);
        TRANSLITERATION.put('J', 1);
        TRANSLITERATION.put('K', 2);
        TRANSLITERATION.put('L', 3);
        TRANSLITERATION.put('M', 4);
        TRANSLITERATION.put('N', 5);
        TRANSLITERATION.put('P', 7);
        TRANSLITERATION.put('R', 9);
        TRANSLITERATION.put('S', 2);
        TRANSLITERATION.put('T', 3);
        TRANSLITERATION.put('U', 4);
        TRANSLITERATION.put('V', 5);
        TRANSLITERATION.put('W', 6);
        TRANSLITERATION.put('X', 7);
        TRANSLITERATION.put('Y', 8);
        TRANSLITERATION.put('Z', 9);

    }

    public  Map<String, Object> decodeVin() {
        String vin = this.vinNumber;
        Map<String, Object> decodedData = new HashMap<>();
        System.out.println(vin);

        // Check VIN length
        if (vin.length() != 17) {
            System.out.println("Invalid Length");
            return null;
        }

        // Check if VIN contains any invalid characters
        if (!vin.matches("^[0-9.A-HJ-NPR-Z]+$")) {
            System.out.println("Contains Invalid Chars");
            return null;
        }

        // Convert VIN characters to transliterated digits
        int[] digits = new int[17];
        for (int i = 0; i < 17; i++) {
            char c = vin.charAt(i);
            digits[i] = Character.isDigit(c) ? Character.getNumericValue(c) : TRANSLITERATION.get(c);
        }

        // Calculate the weighted sum of VIN digits
        int weightedSum = 0;
        for (int i = 0; i < 17; i++) {
            weightedSum += WEIGHTS[i] * digits[i];
        }

        // Calculate the check digit
        int  checkDigit = weightedSum % 11;
        if (checkDigit == 10) {
            checkDigit = 0;
        }

        // Validate the check digit
        if (checkDigit != vin.charAt(8)) {
            System.out.println("Validating check digit");
            System.out.println(checkDigit);
            //return null;
        }


        /*Validate the check digit
        char vinCheckDigit = vin.charAt(8);
        if (Character.isDigit(vinCheckDigit)) {
             TRANSLITERATION.get(vinCheckDigit);
        } else {
             checkDigit == vinCheckDigit - 'A' + 1;
        } */





        //Extracting Data
        String Vin = vin.toUpperCase();
        char fchar= Vin.charAt(0);
        String vis = Vin.substring(0,3);
        String wmi = Vin.substring(0,2);
        char year = Vin.charAt(9);
        String serialNum = Vin.substring(12);



        //Manufacturer,Country and Region Look up Based on first character
        String Mcountry = "";
        String region = "";
        String manufacturer = "";
        String model_year = "";


        //Africa
        if (fchar=='A' ||fchar=='B'||fchar=='C'||fchar=='D'||fchar=='E'||fchar=='F'||fchar=='G'||fchar=='H'){
            region = "Africa";

            switch (wmi) {
                case "AA", "AB", "AC", "AD", "AE", "AF", "AG", "AH" -> {
                    Mcountry = "South Africa";

                    manufacturer = switch (vis) {
                        case "ADM" -> "General Motors";
                        case "AHM" -> "Honda";
                        case "AFA" -> "Ford";
                        case "ADN" -> "Nissan";
                        case "ABM" -> "BMW";
                        case "ADB" -> "Mercedes Benz";
                        case "AHH" -> "Toyota";
                        case "AAV" -> "VW";
                        case "AHT" -> "Hino Truck/combi";
                        case "ABJ" -> "Mitsubishi";
                        case "AJM","AR6" -> "Mazda";
                        case "AJA","ACV" -> "Isuzu";
                        case "AVF" -> "Renault";
                        case "AFZ" -> "Fiat";
                        case "ADX" -> "TATA";
                        case "ADD" -> "UD Trucks";
                        case "AAM" -> "MAN";
                        case "AAK" -> "FAW";
                        case "AAN" -> "Iveco";

                        default -> "General Motors";
                    };
                }
                case "AJ", "AK", "AL", "AM", "AN" -> Mcountry = "Cote D'Ivoure";
                case "BA", "BB", "BC", "BE" -> Mcountry = "Angola";
                case "BF", "BJ", "BK" -> Mcountry = "Kenya";
                case "BL", "BM", "BN", "BP" -> Mcountry = "Tanzania";
                default -> {
                    Mcountry = "Outside S.A";
                    manufacturer = "Unknown manufacturer";
                }
            }

        }

        //Asia
        else if(fchar=='J') {
            Mcountry = "Japan";
            region = "Asia";
            manufacturer = switch (wmi) {
                case "JA","JM" -> "Mitsubishi";
                case "JD" -> "Daihatsu";
                case "JH" -> "Honda";
                case "JN" -> "Nissan";
                case "JS" -> "Suzuki";
                case "JT" -> "Toyota";
                case "JY" -> "Yamaha";
                case "JF" -> "Subaru";
                case "JP" -> "UD TRucks";

                default -> null;
            };
            manufacturer = switch (vis) {
                case "JAL" -> "Isuzu";
                case "JM1", "JM6", "JM0" -> "Mazda";
                case "JA3" -> "Mitsubishi";
                case "JHL","JHM"-> "Honda";
                case "JTJ","JTM" -> "Lexus Toyota";
                case "JTE" -> "Nissan";
                case "JF1" -> "Subaru";
                default -> manufacturer;
            };
        }
        else if (fchar=='L'){
            Mcountry ="China (Mainland)";
            region = "Asia";
            if (vis.equals("LGW")){
                manufacturer = "Haval";
            }
            if (vis.equals("LYV")){
                Mcountry = "Sweden";
                region = "Europe";
                manufacturer = "Volvo";
            }
        }
        else if ((wmi.equals("KA"))||(wmi.equals("KB"))||(wmi.equals("KC"))||(wmi.equals("KD"))||(wmi.equals("KE"))){
            Mcountry = "Sri lanka";
            region = "Asia";
        }
        else if((wmi.equals("KF"))||(wmi.equals("KG"))||(wmi.equals("KH"))||(wmi.equals("KJ"))||(wmi.equals("KK"))){
            Mcountry = "Israel";
            region = "Asia";
        }

        //Europe
        else if (fchar=='V'){
            Mcountry = "France";
            region = "Europe";
            manufacturer = switch (vis) {
                case "VF1", "VF2" -> "Renault";
                case "VF3" -> "Peugeot";
                case "VS7","VF7" -> "Citroen";
                default -> null;
            };
        }
        else if (fchar =='W'){
            region = "Europe";
            Mcountry = "Germany";
            manufacturer = switch (vis) {
                case "WAU" -> "Audi";
                case "WBA", "WBS", "WBX" -> "BMW";
                case "WDB", "WCD","WDD","WDC" -> "Mercedes-Benz";
                case "WPO", "WP1","WO9" -> "Porsche";
                case "WMW" -> "Mini Cooper";
                case "WOV" -> "Opel";
                case "WFO" -> "Ford";
                case "WV1" -> "VW";
                default -> null;
            };
        }


        //Others
        else if (fchar=='1') {
            region = "American";
            Mcountry = "Canada/USA";

            switch (vis) {
                case "1B3" -> manufacturer = "Dodge";
                case "1C4","1J4" -> manufacturer = "Jeep";
                case "1C3" -> {
                    region = "Europe";
                    Mcountry = "Italy";
                    manufacturer = "Alfa Romeo";
                }
            }

        }
        else if (fchar=='2') {
            region = "American";
            Mcountry = "Canada/USA";
          if (vis.equals("2B3")){
              manufacturer="Dodge";
          }
          else if(vis.equals("2C4")){
              manufacturer ="Chrysler";
          }

        }
        else if (fchar=='3') {
            region = "American";
            Mcountry = "Mexico";

            if (vis.equals("3C4")){
                manufacturer = "Jeep";
            }

        }
        else if (fchar=='4') {
            region = "Asia";
            Mcountry = "Japan";

            if (vis.equals("4A3")){
                manufacturer = "Mitsubishi";
            }
            if (vis.equals("4A4")){
                manufacturer = "Mitsubishi";
            }

            if (vis.equals("4C3")){
                region = "Europe";
                Mcountry ="Italy";
                manufacturer = "Alfa Romeo";
            }

        }
        else if (fchar=='S') {
            region = "Britain";
            Mcountry = "England";

            manufacturer = switch (vis) {
                case "SAJ","SAL","SAD" -> "Jaguar Land Rover";
                case "SCA" -> "Rolls Royce";
                case "SCB" -> "Bentley";
                default -> manufacturer;
            };


        }
        else if (fchar=='M') {
            region="India";
            Mcountry = "Pune Maharashtra";
            switch (vis) {
                case "MAT" -> manufacturer = "TATA Motors";
                case "MA1" -> manufacturer = "Mahindra";
                case "MCA" -> {
                    region = "American";
                    Mcountry = "Canada/USA";
                    manufacturer = "Jeep";
                }
                case "MEE" -> {
                    Mcountry = "France";
                    region = "Europe";
                    manufacturer = "Renault";
                }
                case "MA3" -> {
                    region = "Asia";
                    Mcountry = "Japan";
                    manufacturer = "Suzuki";
                }
            }

        }
        else if (fchar=='Z') {
            region = "Europe";
            Mcountry = "Italy";

            manufacturer = switch (vis) {
                case "Z8P" -> "Jeep";
                case "ZAR" -> "Alfa Romeo";
                case "ZFF" -> "Ferrari";
                case "ZHW" -> "Lamborghini";
                case "ZAM" -> "Maserati";
                case "ZFA" -> "Fiat";
                default -> manufacturer;
            };

        }
        else if (fchar=='K') {
            region="Asia";
            Mcountry ="South Korea";
            switch (vis) {
                case "KMH" -> manufacturer = "Hyundai";
                case "KNA" -> manufacturer = "Kia";
                case "KL1" -> {
                    region ="American";
                    Mcountry = "USA";
                    manufacturer = "Chevrolet";
                }
                case "KMF" -> {
                    manufacturer ="Honda";
                }


            }

        }
        else if (fchar=='Y'){
            if (vis.equals("YV1")){
                Mcountry = "Sweden";
                region = "Europe";
                manufacturer = "Volvo";
            }
        }
        else if (fchar =='T'){
            if (vis.equals("TMA")){
                region="Asia";
                Mcountry ="South Korea";
                manufacturer = "Hyundai";
            }
        }
        else if (fchar=='U'){
            if (vis.equals("USY")){
                region="Asia";
                Mcountry ="South Korea";
                manufacturer ="Kia";
            }
        }
        //Model Year Look up from year 2000
        switch (year) {
            case 'Y' -> model_year = "2000";
            case 'A' -> model_year = "2010";
            case 'L','0' -> model_year = "2020";
            case '1' -> model_year = "2001";
            case 'B' -> model_year = "2011";
            case 'M' -> model_year = "2021";
            case '2' -> model_year = "2002";
            case 'C' -> model_year = "2012";
            case 'N' -> model_year = "2022";
            case '3' -> model_year = "2003";
            case 'D' -> model_year = "2013";
            case 'P' -> model_year = "2023";
            case '4' -> model_year = "2004";
            case 'E' -> model_year = "2014";
            case 'R' -> model_year = "2024";
            case '5' -> model_year = "2005";
            case 'F' -> model_year = "2015";
            case 'S' -> model_year = "2025";
            case '6' -> model_year = "2006";
            case 'G' -> model_year = "2016";
            case 'T' -> model_year = "2026";
            case '7' -> model_year = "2007";
            case 'H' -> model_year = "2017";
            case 'V' -> model_year = "2027";
            case '8' -> model_year = "2008";
            case 'J' -> model_year = "2018";
            case 'W' -> model_year = "2028";
            case '9' -> model_year = "2009";
            case 'K' -> model_year = "2019";
            case 'X' -> model_year = "2029";
        }



        //Extract Decoded information
        String imageUrl = "";
        String imageBasePath= "https://images2.imgbox.com/";


        imageUrl = switch (manufacturer) {
            case "General Motors" -> imageBasePath + "96/c2/LHVumRGj_o.png";
            case "BMW" -> imageBasePath + "09/a5/gk1u5byx_o.png";
            case "Ford" -> imageBasePath + "1c/6b/Wa42ZSMJ_o.png";
            case "Mazda" -> imageBasePath + "79/ce/PIew9R5a_o.png";
            case "Mercedes-Benz" -> imageBasePath + "25/bc/tUYCStEB_o.png";
            case "Nissan" -> imageBasePath + "c4/68/HazC3pxk_o.png";
            case "Toyota" -> imageBasePath + "9a/24/mJWoRJ4n_o.png";
            case "VW" -> imageBasePath + "79/fd/c012sWbt_o.png";
            case "Renault" -> imageBasePath + "ce/66/YOikwa5N_o.png";
            case "Hino Truck/combi" -> imageBasePath + "5b/90/Tvc712HR_o.png";
            case "Citroen" -> imageBasePath + "df/fe/oRBaNGrI_o.png";
            case "Honda" -> imageBasePath + "3b/9e/N1j4ZOXI_o.png";
            case "Peugeot" -> imageBasePath + "27/70/9kEKrjH7_o.png";
            case "Dodge" -> imageBasePath + "e8/81/BsgAw1M8_o.png";
            case "Jaguar Land Rover" -> imageBasePath + "c3/9b/GUsoUIrg_o.png";
            case "TATA Motors" -> imageBasePath + "da/54/whQVP2Vk_o.png";
            case "Porsche" -> imageBasePath + "78/62/d353tfJS_o.png";
            case "Mitsubishi" -> imageBasePath + "d3/55/hXFBV1J7_t.png";
            case "Alfa Romeo" -> imageBasePath + "e7/5a/uq2SCvs0_o.png";
            case "Ferrari" -> imageBasePath + "b5/42/4MMguRQO_o.png";
            case "Lamborgini" -> imageBasePath + "ed/07/ZzDP4m3q_o.png";
            case "Maserati" -> imageBasePath + "3b/d9/Su7nQsxq_o.png";
            case "Mahindra" -> imageBasePath + "fc/4b/ubPz7Pli_o.png";
            case "Bentley" -> imageBasePath + "1d/1a/VoEWdFd5_o.png";
            case "Rolls Royce" -> imageBasePath + "7f/64/hRhatJSl_o.png";
            case "Opel" -> imageBasePath + "61/25/vB5cfYik_o.png";
            case "Subaru" -> imageBasePath + "c8/c1/8VDGl7MZ_o.png";
            case "Isuzu" -> imageBasePath + "cf/34/97pw3a53_o.png";
            case "FAW" -> imageBasePath + "a8/62/uELOsP14_o.png";
            case "Volvo" -> imageBasePath + "80/7c/IwfTM5FP_o.png";
            case "Mini Cooper" -> imageBasePath + "79/f3/JbnWU0IM_o.png";
            case "Man" -> imageBasePath + "09/c5/Qc4B8OIQ_o.png";
            case "Lexus Toyota" -> imageBasePath + "3a/c2/yHctcojA_o.png";
            case "Iveco" -> imageBasePath + "90/ba/DkTxjtEh_o.png";
            case "Hyundai" -> imageBasePath + "12/47/Axsfk8BX_o.png";
            case "Chrysler" -> imageBasePath + "c5/cc/YTKQKVyd_o.png";
            case "Chevrolet" -> imageBasePath + "63/c5/j4zYgTqD_o.png";
            case "Fiat" -> imageBasePath + "82/a4/pzcnyc4e_o.png";
            case "Kia" -> imageBasePath + "23/ec/HdpXKG2g_o.png";
            case "Suzuki" -> imageBasePath + "23/ec/HdpXKG2g_o.png";

            default -> imageBasePath + "14/f8/1aFbQqtX_o.png";
        };


        decodedData.put("VIN",this.vinNumber);
            decodedData.put("Country",Mcountry);
            decodedData.put("Region",region);
            decodedData.put("Manufacturer",manufacturer);
            decodedData.put("model_year",model_year);
            decodedData.put("plantCode",serialNum);
            decodedData.put("checkDigit",checkDigit);
            decodedData.put("ImageUrl",imageUrl);









        return  decodedData;

    }


}
