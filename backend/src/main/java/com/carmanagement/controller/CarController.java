package com.carmanagement.controller;

import com.carmanagement.model.Car;
import com.carmanagement.model.FuelEntry;
import com.carmanagement.dto.ErrorResponse;
import com.carmanagement.dto.FuelStatsResponse;
import com.carmanagement.service.CarService;
import com.carmanagement.util.ValidationUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cars")
@Tag(name = "Car Management", description = "APIs for managing cars and fuel entries")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @Operation(summary = "Create a new car", description = "Register a new car in the system with brand, model, and year information")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Car created successfully", content = @Content(schema = @Schema(implementation = Car.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    @PostMapping
    public ResponseEntity<?> createCar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Car details to create", required = true, content = @Content(schema = @Schema(example = "{\"brand\": \"Toyota\", \"model\": \"Corolla\", \"year\": 2018}"))) @RequestBody Map<String, Object> request) {
        String brand = (String) request.get("brand");
        String model = (String) request.get("model");
        Integer year = (Integer) request.get("year");

        // Validate input
        List<String> errors = ValidationUtil.validateCarInput(brand, model, year);
        if (!errors.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(errors, HttpStatus.BAD_REQUEST.value()));
        }

        try {
            Car car = carService.createCar(brand, model, year);
            return ResponseEntity.status(HttpStatus.CREATED).body(car);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST.value()));
        }
    }

    @Operation(summary = "List all cars", description = "Retrieve a list of all registered cars in the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved list of cars", content = @Content(schema = @Schema(implementation = Car.class)))
    })
    @GetMapping
    public ResponseEntity<List<Car>> getAllCars() {
        return ResponseEntity.ok(carService.getAllCars());
    }

    @Operation(summary = "Add fuel entry", description = "Add a new fuel entry for a specific car with liters, price, and odometer reading")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Fuel entry added successfully", content = @Content(schema = @Schema(implementation = FuelEntry.class))),
            @ApiResponse(responseCode = "404", description = "Car not found"),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    @PostMapping("/{id}/fuel")
    public ResponseEntity<?> addFuel(
            @Parameter(description = "ID of the car to add fuel entry", required = true) @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Fuel entry details", required = true, content = @Content(schema = @Schema(example = "{\"liters\": 40, \"price\": 52.5, \"odometer\": 45000}"))) @RequestBody Map<String, Object> request) {

        // Check if car exists first
        Car car = carService.getCarById(id);
        if (car == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Car not found with ID: " + id, HttpStatus.NOT_FOUND.value()));
        }

        Double liters = ((Number) request.get("liters")).doubleValue();
        Double price = ((Number) request.get("price")).doubleValue();
        Integer odometer = (Integer) request.get("odometer");

        // Validate fuel entry input
        List<String> errors = ValidationUtil.validateFuelEntryInput(liters, price, odometer);
        if (!errors.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(errors, HttpStatus.BAD_REQUEST.value()));
        }

        // Validate odometer sequence
        String odometerError = ValidationUtil.validateOdometerSequence(car, odometer);
        if (odometerError != null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(odometerError, HttpStatus.BAD_REQUEST.value()));
        }

        FuelEntry entry = carService.addFuelEntry(id, liters, price, odometer);
        return ResponseEntity.status(HttpStatus.CREATED).body(entry);
    }

    @Operation(summary = "Get fuel statistics", description = "Retrieve fuel consumption statistics for a specific car including total fuel, total cost, and average consumption per 100km")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved fuel statistics", content = @Content(schema = @Schema(implementation = FuelStatsResponse.class))),
            @ApiResponse(responseCode = "404", description = "Car not found")
    })
    @GetMapping("/{id}/fuel/stats")
    public ResponseEntity<?> getFuelStats(
            @Parameter(description = "ID of the car to get statistics", required = true) @PathVariable Long id) {
        FuelStatsResponse stats = carService.getFuelStats(id);

        if (stats == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Car not found with ID: " + id, HttpStatus.NOT_FOUND.value()));
        }

        return ResponseEntity.ok(stats);
    }
}