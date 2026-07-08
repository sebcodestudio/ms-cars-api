package com.demo.example.cars.repository;

import com.demo.example.cars.model.Car;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.Update;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CarRepository extends MongoRepository<Car, String> {
    Optional<Car> findByIdAndStatus(String id, String status);

    @Query("{ '_id': ?0, 'status': '1' }")
    @Update("{ '$set': { 'status': '0' } }")
    long updateStatusToInactive(String id);
}
