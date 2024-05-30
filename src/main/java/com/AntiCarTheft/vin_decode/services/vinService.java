package com.AntiCarTheft.vin_decode.services;

import com.AntiCarTheft.vin_decode.dto.vinResponse;
import com.AntiCarTheft.vin_decode.model.decode_vin;
import com.AntiCarTheft.vin_decode.repository.VinRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import com.AntiCarTheft.vin_decode.dto.vinRequest;

import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class vinService {
    private final VinRepository vinRepository;

    public void saveVin(vinRequest vinrequest) {
        decode_vin decode = decode_vin
                .builder()
                .vinNumber(vinrequest.getVinNumber())
                .manufacturer(vinrequest.getManufacturer())
                .region(vinrequest.getRegion())
                .serialNumber(vinrequest.getSerialNumber())
                .country(vinrequest.getCountry())
                .year(vinrequest.getYear())
                .build();
        vinRepository.save(decode);
        log.info("VIN details saved successfully", decode.getVinNumber());
    }

    public void saveVinInfo(HashMap decoded) {
        decode_vin decode = decode_vin
                .builder()
                .vinNumber((String) decoded.get("VIN"))
                .manufacturer((String) decoded.get("Manufacturer"))
                .region((String) decoded.get("Region"))
                .country((String) decoded.get("Country"))
                .year((String) decoded.get("model_year"))
                .serialNumber( (String) decoded.get("serialNumber"))

                .build();
        vinRepository.save(decode);
        log.info("VIN: {} details saved successfully", decode.getVinNumber());
    }

    public List<vinResponse> getAll() {
        List<decode_vin> vins = vinRepository.findAll();
        return vins.stream().map(this::mapToVinResponse).toList();
    }

    public List<Object> decodeData(String vin) {
        vinDecoder vinDecoder = new vinDecoder(vin);
        Map<String, Object> decodedData = vinDecoder.decodeVin();
        if (decodedData != null) {
            saveVinInfo((HashMap) decodedData);
            return new ArrayList<>(decodedData.values());
        } else {
            log.error("Invalid VIN: {}", vin);
            return null;
        }
    }

    public vinResponse getCarByVin(String vin) {
        Optional<decode_vin> optionalCar = vinRepository.findByVinNumber(vin);
        if (optionalCar.isPresent()) {
            return mapToVinResponse(optionalCar.get());
        } else {
            log.error("Car not found with VIN: {}", vin);
            return null;
        }
    }

    public void updateVin(String vin, vinRequest vinrequest) {
        Optional<decode_vin> optionalCar = vinRepository.findByVinNumber(vin);
        if (optionalCar.isPresent()) {
            decode_vin existingCar = optionalCar.get();
            existingCar.setVinNumber(vinrequest.getVinNumber());
            existingCar.setManufacturer(vinrequest.getManufacturer());
            existingCar.setRegion(vinrequest.getRegion());
            existingCar.setSerialNumber(vinrequest.getSerialNumber());
            existingCar.setCountry(vinrequest.getCountry());
            existingCar.setYear(vinrequest.getYear());
            vinRepository.save(existingCar);
            log.info("Car updated successfully");
        } else {
            log.error("Car not found with VIN: {}", vin);
        }
    }

    public void deleteVin(String vin) {
        vinRepository.deleteByVinNumber(vin);
    }

    private vinResponse mapToVinResponse(decode_vin vins) {
        return vinResponse.builder()
                .vinNumber(vins.getVinNumber())
                .manufacturer(vins.getManufacturer())
                .region(vins.getRegion())
                .serialNumber(vins.getSerialNumber())
                .country(vins.getCountry())
                .year(vins.getYear())
                .build();
    }
}
