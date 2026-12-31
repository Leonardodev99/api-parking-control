package com.clafaleo.parking_control.services;

import org.springframework.stereotype.Service;

import com.clafaleo.parking_control.models.ParkingSpotModel;
import com.clafaleo.parking_control.repositories.ParkingSpotRepository;

import jakarta.transaction.Transactional;

@Service
public class ParkingSpotService {

    final ParkingSpotRepository parkingSpotRepository;

    ParkingSpotService(ParkingSpotRepository parkingSpotRepository) {
        this.parkingSpotRepository = parkingSpotRepository;
    }

    @Transactional
    public ParkingSpotModel save(ParkingSpotModel parkingSpotModel) {
        
        return  parkingSpotRepository.save(parkingSpotModel);
    }

}
