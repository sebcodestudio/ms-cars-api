package com.demo.example.cars.service.impl;

import com.demo.example.cars.exception.CarNotFoundException;
import com.demo.example.cars.model.Car;
import com.demo.example.cars.repository.CarRepository;
import com.demo.example.cars.service.CarService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class CarServiceImpl implements CarService {

    private final CarRepository carsRepository;

    @Override
    public List<Car> listCar() {
        return Optional.of(carsRepository.findAll().stream().filter(Car::isStatus).toList())
                .filter(lista -> !lista.isEmpty())
                .orElseThrow(() -> new CarNotFoundException("No se encontraron carros activos"));
    }

    @Override
    public Car getCar(String id) {
        return carsRepository.findByIdAndStatus(id, "1")
                .orElseThrow(() -> new CarNotFoundException("El auto con ID " + id + " no fue encontrado o está inactivo"));
    }

    @Override
    public boolean deleteCar(String id) {
        Car car = carsRepository.findByIdAndStatus(id, "1")
                .orElseThrow(() -> new CarNotFoundException("El auto con ID " + id + " no fue encontrado o está inactivo"));
//        car.setStatus(false);
//        carsRepository.save(car);
        long registrosModificados = carsRepository.updateStatusToInactive(id);
        return true;
    }

}
