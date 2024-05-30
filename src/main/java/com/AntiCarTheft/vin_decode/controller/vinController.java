package com.AntiCarTheft.vin_decode.controller;

import com.AntiCarTheft.vin_decode.dto.vinRequest;
import com.AntiCarTheft.vin_decode.dto.vinResponse;
import com.AntiCarTheft.vin_decode.services.vinService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api")
@RequiredArgsConstructor
public class vinController {
    private final vinService vinservice;

    @PostMapping
    public ResponseEntity<String> createCar(@RequestBody vinRequest vinrequest) {
        try {
            vinservice.saveVin(vinrequest);
            return ResponseEntity.status(HttpStatus.CREATED).body("Car created successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error creating car");
        }
    }
    @GetMapping("/decode")
    public ResponseEntity<?> decodeData(@RequestParam String vin) {
        try {
            List<Object> decoded = vinservice.decodeData(vin);
            return ResponseEntity.status(HttpStatus.OK).body(decoded);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error decoding data");
        }
    }

    @GetMapping("/getAll")
    public ResponseEntity<?> getAll() {
        try {
            List<vinResponse> allCars = vinservice.getAll();
            return ResponseEntity.status(HttpStatus.OK).body(allCars);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error getting all cars");
        }
    }

    @GetMapping("/{vin}")
    public ResponseEntity<?> getCarByVin(@PathVariable String vin) {
        try {
            vinResponse car = vinservice.getCarByVin(vin);

            return ResponseEntity.status(HttpStatus.OK).body(car);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error getting car by VIN");
        }
    }

    @PutMapping("/{vin}")
    public ResponseEntity<String> updateCar(@PathVariable String vin, @RequestBody vinRequest vinrequest) {
        try {
            vinservice.updateVin(vin, vinrequest);
            return ResponseEntity.status(HttpStatus.OK).body("Car updated successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error updating car");
        }
    }

    @DeleteMapping("/{vin}")
    public ResponseEntity<String> deleteCar(@PathVariable String vin) {
        try {
            vinservice.deleteVin(vin);
            return ResponseEntity.status(HttpStatus.OK).body("Car deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error deleting car");
        }
    }
}
