package com.carmanagement.service;

import com.carmanagement.dto.FuelStatsResponse;
import com.carmanagement.model.Car;
import com.carmanagement.model.FuelEntry;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CarServiceTest {

    private CarService carService;

    @BeforeEach
    void setUp() {
        carService = new CarService();
    }

    @Test
    void testCreateCar() {
        Car car = carService.createCar("Toyota", "Corolla", 2018);

        assertNotNull(car);
        assertEquals("Toyota", car.getBrand());
        assertEquals("Corolla", car.getModel());
        assertEquals(2018, car.getYear());
        assertEquals(1L, car.getId());
        assertNotNull(car.getFuelEntries());
        assertTrue(car.getFuelEntries().isEmpty());
    }

    @Test
    void testCreateMultipleCars_UniqueIds() {
        Car car1 = carService.createCar("Toyota", "Corolla", 2018);
        Car car2 = carService.createCar("Honda", "Civic", 2020);

        assertEquals(1L, car1.getId());
        assertEquals(2L, car2.getId());
        assertNotEquals(car1.getId(), car2.getId());
    }

    @Test
    void testCreateDuplicateCar_ThrowsException() {
        carService.createCar("Toyota", "Corolla", 2018);

        // Attempting to create duplicate car should throw exception
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> carService.createCar("Toyota", "Corolla", 2018));

        assertTrue(exception.getMessage().contains("already exists"));
        assertTrue(exception.getMessage().contains("Toyota"));
        assertTrue(exception.getMessage().contains("Corolla"));
        assertTrue(exception.getMessage().contains("2018"));
    }

    @Test
    void testCreateDuplicateCar_CaseInsensitive() {
        carService.createCar("Toyota", "Corolla", 2018);

        // Different case should still be detected as duplicate
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> carService.createCar("TOYOTA", "COROLLA", 2018));

        assertTrue(exception.getMessage().contains("already exists"));
    }

    @Test
    void testCreateSimilarCar_DifferentYear_Allowed() {
        Car car1 = carService.createCar("Toyota", "Corolla", 2018);
        Car car2 = carService.createCar("Toyota", "Corolla", 2019);

        assertNotNull(car1);
        assertNotNull(car2);
        assertNotEquals(car1.getId(), car2.getId());
    }

    @Test
    void testGetAllCars() {
        carService.createCar("Toyota", "Corolla", 2018);
        carService.createCar("Honda", "Civic", 2020);

        List<Car> cars = carService.getAllCars();

        assertEquals(2, cars.size());
    }

    @Test
    void testGetAllCars_Empty() {
        List<Car> cars = carService.getAllCars();

        assertTrue(cars.isEmpty());
    }

    @Test
    void testGetCarById() {
        Car created = carService.createCar("Toyota", "Corolla", 2018);

        Car retrieved = carService.getCarById(created.getId());

        assertNotNull(retrieved);
        assertEquals(created.getId(), retrieved.getId());
        assertEquals("Toyota", retrieved.getBrand());
    }

    @Test
    void testGetCarById_NotFound() {
        Car car = carService.getCarById(999L);

        assertNull(car);
    }

    @Test
    void testAddFuelEntry() {
        Car car = carService.createCar("Toyota", "Corolla", 2018);

        FuelEntry entry = carService.addFuelEntry(car.getId(), 40.0, 52.5, 45000);

        assertNotNull(entry);
        assertEquals(40.0, entry.getLiters());
        assertEquals(52.5, entry.getPrice());
        assertEquals(45000, entry.getOdometer());

        Car retrieved = carService.getCarById(car.getId());
        assertEquals(1, retrieved.getFuelEntries().size());
    }

    @Test
    void testAddFuelEntry_CarNotFound() {
        FuelEntry entry = carService.addFuelEntry(999L, 40.0, 52.5, 45000);

        assertNull(entry);
    }

    @Test
    void testGetFuelStats_NoEntries() {
        Car car = carService.createCar("Toyota", "Corolla", 2018);

        FuelStatsResponse stats = carService.getFuelStats(car.getId());

        assertNotNull(stats);
        assertEquals(0.0, stats.getTotalFuel());
        assertEquals(0.0, stats.getTotalCost());
        assertEquals(0.0, stats.getAvgConsumptionPer100Km());
    }

    @Test
    void testGetFuelStats_OneEntry() {
        Car car = carService.createCar("Toyota", "Corolla", 2018);
        carService.addFuelEntry(car.getId(), 40.0, 52.5, 45000);

        FuelStatsResponse stats = carService.getFuelStats(car.getId());

        assertNotNull(stats);
        assertEquals(40.0, stats.getTotalFuel());
        assertEquals(52.5, stats.getTotalCost());
        assertEquals(0.0, stats.getAvgConsumptionPer100Km()); // Can't calculate with 1 entry
    }

    @Test
    void testGetFuelStats_MultipleEntries() {
        Car car = carService.createCar("Toyota", "Corolla", 2018);
        carService.addFuelEntry(car.getId(), 50.0, 70.0, 10000);
        carService.addFuelEntry(car.getId(), 48.0, 67.2, 10600);
        carService.addFuelEntry(car.getId(), 52.0, 72.8, 11250);

        FuelStatsResponse stats = carService.getFuelStats(car.getId());

        assertNotNull(stats);
        assertEquals(150.0, stats.getTotalFuel());
        assertEquals(210.0, stats.getTotalCost());

        // Distance: 11250 - 10000 = 1250 km
        // Avg consumption: (150 / 1250) * 100 = 12.0 L/100km
        assertEquals(12.0, stats.getAvgConsumptionPer100Km(), 0.01);
    }

    @Test
    void testGetFuelStats_CarNotFound() {
        FuelStatsResponse stats = carService.getFuelStats(999L);

        assertNull(stats);
    }

    @Test
    void testFuelStatsCalculation_AccurateMath() {
        Car car = carService.createCar("BMW", "X5", 2022);

        // Add fuel at odometer 50000
        carService.addFuelEntry(car.getId(), 60.0, 90.0, 50000);
        // Add fuel at odometer 50750 (traveled 750 km)
        carService.addFuelEntry(car.getId(), 55.0, 82.5, 50750);

        FuelStatsResponse stats = carService.getFuelStats(car.getId());

        // Total: 115 liters, Distance: 750 km
        // Expected: (115 / 750) * 100 = 15.333... L/100km
        assertEquals(115.0, stats.getTotalFuel());
        assertEquals(172.5, stats.getTotalCost());
        assertEquals(15.333, stats.getAvgConsumptionPer100Km(), 0.01);
    }
}