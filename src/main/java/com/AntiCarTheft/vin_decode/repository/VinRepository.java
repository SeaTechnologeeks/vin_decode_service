package com.AntiCarTheft.vin_decode.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.AntiCarTheft.vin_decode.model.decode_vin;

import java.util.Optional;

public interface VinRepository extends MongoRepository<decode_vin, String> {
    Optional<decode_vin> findByVinNumber(String vin);
    void deleteByVinNumber(String vin);
}
