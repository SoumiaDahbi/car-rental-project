package com.carrental.service;

import com.carrental.entity.Car;
import com.carrental.repository.CarRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CarService {

    private final CarRepository carRepository;

    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    public List<Car> getAvailableCars() {
        return carRepository.findByAvailableTrue();
    }

    public Car getCarById(Long id) {
        return carRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Véhicule introuvable avec l'id : " + id
                ));
    }

    public Car addCar(Car car) {
        if (car.getBrand() != null) {
            car.setBrand(car.getBrand().trim());
        }
        if (car.getModel() != null) {
            car.setModel(car.getModel().trim());
        }
        if (car.getTransmission() != null) {
            car.setTransmission(car.getTransmission().trim());
        }
        if (car.getFuelType() != null) {
            car.setFuelType(car.getFuelType().trim());
        }
        if (car.getLicensePlate() != null) {
            String plate = car.getLicensePlate().trim();
            car.setLicensePlate(plate);
            if (carRepository.existsByLicensePlate(plate)) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Un véhicule avec l'immatriculation '" + plate + "' existe déjà."
                );
            }
        }

        if (car.getImageUrl() == null || car.getImageUrl().isBlank()) {
            car.setImageUrl(Car.DEFAULT_IMAGE);
        } else {
            car.setImageUrl(car.getImageUrl().trim());
        }

        return carRepository.save(car);
    }

    public Car updateCar(Long id, Car updated) {
        Car existing = getCarById(id);

        if (updated.getLicensePlate() != null) {
            String newPlate = updated.getLicensePlate().trim();
            if (!newPlate.equalsIgnoreCase(existing.getLicensePlate())
                    && carRepository.existsByLicensePlate(newPlate)) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Un véhicule avec l'immatriculation '" + newPlate + "' existe déjà."
                );
            }
            existing.setLicensePlate(newPlate);
        }

        existing.setBrand(updated.getBrand() != null ? updated.getBrand().trim() : null);
        existing.setModel(updated.getModel() != null ? updated.getModel().trim() : null);
        existing.setYear(updated.getYear());
        existing.setDailyPrice(updated.getDailyPrice());
        existing.setTransmission(updated.getTransmission() != null ? updated.getTransmission().trim() : null);
        existing.setFuelType(updated.getFuelType() != null ? updated.getFuelType().trim() : null);
        existing.setSeats(updated.getSeats());
        existing.setAvailable(updated.isAvailable());

        if (updated.getImageUrl() == null || updated.getImageUrl().isBlank()) {
            existing.setImageUrl(Car.DEFAULT_IMAGE);
        } else {
            existing.setImageUrl(updated.getImageUrl().trim());
        }

        return carRepository.save(existing);
    }

    public void deleteCar(Long id) {
        Car existing = getCarById(id);
        carRepository.delete(existing);
    }
}