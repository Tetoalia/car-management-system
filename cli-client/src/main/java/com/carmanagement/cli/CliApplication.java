package com.carmanagement.cli;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;

public class CliApplication {
    
    private static final String BASE_URL = "http://localhost:8080/api/cars";
    private static final HttpClient httpClient = HttpClient.newHttpClient();
    private static final Gson gson = new Gson();

    public static void main(String[] args) {
        if (args.length == 0) {
            printUsage();
            return;
        }

        try {
            String command = args[0];
            
            switch (command) {
                case "create-car":
                    handleCreateCar(args);
                    break;
                case "add-fuel":
                    handleAddFuel(args);
                    break;
                case "fuel-stats":
                    handleFuelStats(args);
                    break;
                default:
                    System.out.println("Unknown command: " + command);
                    printUsage();
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static void handleCreateCar(String[] args) throws Exception {
        Map<String, String> params = parseArgs(args);
        
        if (!params.containsKey("brand") || !params.containsKey("model") || !params.containsKey("year")) {
            System.out.println("Missing required parameters: --brand, --model, --year");
            return;
        }

        // Validate brand and model are not empty
        String brand = params.get("brand");
        String model = params.get("model");
        if (brand == null || brand.trim().isEmpty()) {
            System.out.println("Error: Brand cannot be empty");
            return;
        }
        if (model == null || model.trim().isEmpty()) {
            System.out.println("Error: Model cannot be empty");
            return;
        }

        // Validate year
        int year;
        try {
            year = Integer.parseInt(params.get("year"));
        } catch (NumberFormatException e) {
            System.out.println("Error: Year must be a valid number");
            return;
        }
        
        if (year < 1900 || year > 2100) {
            System.out.println("Error: Year must be between 1900 and 2100");
            return;
        }

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("brand", brand);
        requestBody.put("model", model);
        requestBody.put("year", year);

        String jsonBody = gson.toJson(requestBody);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 201) {
            JsonObject car = gson.fromJson(response.body(), JsonObject.class);
            System.out.println("Car created successfully!");
            System.out.println("Car ID: " + car.get("id").getAsLong());
            System.out.println("Brand: " + car.get("brand").getAsString());
            System.out.println("Model: " + car.get("model").getAsString());
            System.out.println("Year: " + car.get("year").getAsInt());
        } else {
            System.out.println("Failed to create car. Status: " + response.statusCode());
        }
    }

    private static void handleAddFuel(String[] args) throws Exception {
        Map<String, String> params = parseArgs(args);
        
        if (!params.containsKey("carId") || !params.containsKey("liters") || 
            !params.containsKey("price") || !params.containsKey("odometer")) {
            System.out.println("Missing required parameters: --carId, --liters, --price, --odometer");
            return;
        }

        // Validate carId
        String carId = params.get("carId");
        try {
            Long.parseLong(carId);
        } catch (NumberFormatException e) {
            System.out.println("Error: Car ID must be a valid number");
            return;
        }
        
        // Validate liters
        double liters;
        try {
            liters = Double.parseDouble(params.get("liters"));
        } catch (NumberFormatException e) {
            System.out.println("Error: Liters must be a valid number");
            return;
        }
        if (liters <= 0) {
            System.out.println("Error: Liters must be greater than 0");
            return;
        }
        
        // Validate price
        double price;
        try {
            price = Double.parseDouble(params.get("price"));
        } catch (NumberFormatException e) {
            System.out.println("Error: Price must be a valid number");
            return;
        }
        if (price <= 0) {
            System.out.println("Error: Price must be greater than 0");
            return;
        }
        
        // Validate odometer
        int odometer;
        try {
            odometer = Integer.parseInt(params.get("odometer"));
        } catch (NumberFormatException e) {
            System.out.println("Error: Odometer must be a valid number");
            return;
        }
        if (odometer <= 0) {
            System.out.println("Error: Odometer must be greater than 0");
            return;
        }

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("liters", liters);
        requestBody.put("price", price);
        requestBody.put("odometer", odometer);

        String jsonBody = gson.toJson(requestBody);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + carId + "/fuel"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 201) {
            System.out.println("Fuel entry added successfully!");
        } else if (response.statusCode() == 404) {
            System.out.println("Car not found with ID: " + carId);
        } else {
            System.out.println("Failed to add fuel. Status: " + response.statusCode());
        }
    }

    private static void handleFuelStats(String[] args) throws Exception {
        Map<String, String> params = parseArgs(args);
        
        if (!params.containsKey("carId")) {
            System.out.println("Missing required parameter: --carId");
            return;
        }

        // Validate carId
        String carId = params.get("carId");
        try {
            Long.parseLong(carId);
        } catch (NumberFormatException e) {
            System.out.println("Error: Car ID must be a valid number");
            return;
        }

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + carId + "/fuel/stats"))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            JsonObject stats = gson.fromJson(response.body(), JsonObject.class);
            System.out.println("Fuel Statistics:");
            System.out.printf("Total fuel: %.1f L%n", stats.get("totalFuel").getAsDouble());
            System.out.printf("Total cost: %.2f%n", stats.get("totalCost").getAsDouble());
            System.out.printf("Average consumption: %.1f L/100km%n", 
                    stats.get("avgConsumptionPer100Km").getAsDouble());
        } else if (response.statusCode() == 404) {
            System.out.println("Car not found with ID: " + carId);
        } else {
            System.out.println("Failed to get stats. Status: " + response.statusCode());
        }
    }

    private static Map<String, String> parseArgs(String[] args) {
        Map<String, String> params = new HashMap<>();
        for (int i = 1; i < args.length; i += 2) {
            if (args[i].startsWith("--") && i + 1 < args.length) {
                String key = args[i].substring(2);
                String value = args[i + 1];
                params.put(key, value);
            }
        }
        return params;
    }

    private static void printUsage() {
        System.out.println("Usage:");
        System.out.println("  create-car --brand <brand> --model <model> --year <year>");
        System.out.println("  add-fuel --carId <id> --liters <liters> --price <price> --odometer <odometer>");
        System.out.println("  fuel-stats --carId <id>");
    }
}