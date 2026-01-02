# Car Management & Fuel Tracking System

A full-stack car management system with REST API backend and CLI client for tracking vehicles and fuel consumption.

## 📋 Project Overview

This system consists of two main components:
- **Backend Server**: Spring Boot REST API with in-memory storage and manual servlet implementation
- **CLI Client**: Standalone Java application using HttpClient to interact with the API

## 🏗️ Architecture

car-management-system/
├── backend/          # Spring Boot REST API
└── cli-client/       # Java CLI Application


## ✅ Features

### Backend (Spring Boot)
- ✅ REST API endpoints for car management
- ✅ In-memory storage (no database required)
- ✅ Manual Java Servlet implementation for fuel stats
- ✅ Fuel consumption statistics calculation
- ✅ Proper error handling (404, 400 status codes)

### CLI Client
- ✅ Create new cars
- ✅ Add fuel entries with odometer readings
- ✅ View fuel statistics (total fuel, cost, average consumption)
- ✅ Standalone executable using HttpClient

## 🔧 Prerequisites

- **Java**: JDK 17 or higher
- **Maven**: 3.6+ 
- **Git**: For cloning the repository

Verify installations:
```bash
java -version
mvn -version
git --version
```

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/Tetoalia/car-management-system
cd car-management-system
```

### 2. Running the Backend

Navigate to the backend directory and start the server:

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

The backend will start on **http://localhost:8080**

**Verify the server is running:**
```bash
curl http://localhost:8080/api/cars
```

Expected output: `[]`

### 3. Running the CLI Client

Open a **NEW terminal window** (keep the backend running) and navigate to the cli-client directory:

```bash
cd cli-client
mvn clean package
```

## 📱 CLI Usage

### Create a Car

```bash
java -cp target/cli-client-1.0.0.jar com.carmanagement.cli.CliApplication \
  create-car --brand Toyota --model Corolla --year 2018
```

**Expected Output:**
```
Car created successfully!
Car ID: 1
Brand: Toyota
Model: Corolla
Year: 2018
```

### Add Fuel Entry

```bash
java -cp target/cli-client-1.0.0.jar com.carmanagement.cli.CliApplication \
  add-fuel --carId 1 --liters 40 --price 52.5 --odometer 45000
```

**Expected Output:**
```
Fuel entry added successfully!
```

### View Fuel Statistics

```bash
java -cp target/cli-client-1.0.0.jar com.carmanagement.cli.CliApplication \
  fuel-stats --carId 1
```

**Expected Output:**
```
Fuel Statistics:
Total fuel: 120.0 L
Total cost: 155.00
Average consumption: 6.4 L/100km
```

## 🌐 API Endpoints

### REST API Endpoints

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| POST | `/api/cars` | Create a new car | `{"brand": "Toyota", "model": "Corolla", "year": 2018}` |
| GET | `/api/cars` | List all cars | N/A |
| POST | `/api/cars/{id}/fuel` | Add fuel entry | `{"liters": 40, "price": 52.5, "odometer": 45000}` |
| GET | `/api/cars/{id}/fuel/stats` | Get fuel statistics | N/A |

### Servlet Endpoint

| Method | Endpoint | Description | Query Params |
|--------|----------|-------------|--------------|
| GET | `/servlet/fuel-stats` | Get fuel stats (manual servlet) | `?carId={id}` |

## 📚 API Documentation

This project includes interactive API documentation using Swagger/OpenAPI.

### Access Swagger UI

Once the backend is running, open your browser and navigate to:
```
http://localhost:8080/swagger-ui.html
```

### Features:
- **Interactive API Testing**: Try out all endpoints directly from the browser
- **Request/Response Examples**: See example payloads and responses
- **Schema Documentation**: Detailed information about all data models
- **Try It Out**: Execute API calls without using cURL or Postman

### OpenAPI Specification

The raw OpenAPI JSON specification is available at:
```
http://localhost:8080/v3/api-docs
```

You can import this into tools like Postman or Insomnia for API testing.

## 🧪 Testing the API

### Using cURL

**Create a car:**
```bash
curl -X POST http://localhost:8080/api/cars \
  -H "Content-Type: application/json" \
  -d '{"brand":"Honda","model":"Civic","year":2020}'
```

**Add fuel entry:**
```bash
curl -X POST http://localhost:8080/api/cars/1/fuel \
  -H "Content-Type: application/json" \
  -d '{"liters":45,"price":60,"odometer":50000}'
```

**Get fuel statistics (REST endpoint):**
```bash
curl 'http://localhost:8080/api/cars/1/fuel/stats'
```

**Get fuel statistics (Servlet endpoint):**
```bash
curl 'http://localhost:8080/servlet/fuel-stats?carId=1'
```

## 📊 Example Workflow

Here's a complete example demonstrating the system:

```bash
# 1. Create a car
java -cp target/cli-client-1.0.0-jar-with-dependencies.jar com.carmanagement.cli.CliApplication \
  create-car --brand BMW --model X5 --year 2022

# Output: Car ID: 1

# 2. Add first fuel entry
java -cp target/cli-client-1.0.0-jar-with-dependencies.jar com.carmanagement.cli.CliApplication \
  add-fuel --carId 1 --liters 50 --price 70 --odometer 10000

# 3. Add second fuel entry
java -cp target/cli-client-1.0.0-jar-with-dependencies.jar com.carmanagement.cli.CliApplication \
  add-fuel --carId 1 --liters 48 --price 67.2 --odometer 10600

# 4. Add third fuel entry
java -cp target/cli-client-1.0.0-jar-with-dependencies.jar com.carmanagement.cli.CliApplication \
  add-fuel --carId 1 --liters 52 --price 72.8 --odometer 11250

# 5. View statistics
java -cp target/cli-client-1.0.0-jar-with-dependencies.jar com.carmanagement.cli.CliApplication \
  fuel-stats --carId 1

# Expected Output:
# Total fuel: 150.0 L
# Total cost: 210.00
# Average consumption: 12.0 L/100km
```
## 📚 API Documentation

This project includes interactive API documentation using Swagger/OpenAPI.

### Access Swagger UI

Once the backend is running, open your browser and navigate to:
```
http://localhost:8080/swagger-ui.html
```

### Features:
- **Interactive API Testing**: Try out all endpoints directly from the browser
- **Request/Response Examples**: See example payloads and responses
- **Schema Documentation**: Detailed information about all data models
- **Try It Out**: Execute API calls without using cURL or Postman

### OpenAPI Specification

The raw OpenAPI JSON specification is available at:
```
http://localhost:8080/v3/api-docs
```

You can import this into tools like Postman or Insomnia for API testing.
## 🔍 Implementation Highlights

### 1. In-Memory Storage
- Uses `HashMap` to store cars with auto-incrementing IDs
- Each car maintains a list of fuel entries
- Data persists only during server runtime

### 2. Manual Servlet Implementation
The `FuelStatsServlet` demonstrates:
- Extending `HttpServlet` and overriding `doGet`
- Manual query parameter parsing
- Explicit `Content-Type` and status code setting
- Reuse of the same service layer as REST API

### 3. Fuel Consumption Calculation
Average consumption is calculated as:
```
(Total Liters / Distance Traveled) × 100
```
Where distance = (Max Odometer - Min Odometer)

### 4. Error Handling
- **404 Not Found**: Invalid car ID
- **400 Bad Request**: Missing or invalid parameters
- Proper HTTP status codes on all endpoints

## 🛠️ Troubleshooting

### Backend won't start
- Ensure port 8080 is not in use
- Check Java version: `java -version` (must be 17+)
- Verify Maven installation: `mvn -version`

### CLI can't connect to backend
- Ensure backend is running on http://localhost:8080
- Check firewall settings
- Verify backend logs for any errors

### "Car not found" error
- Use the correct car ID returned when creating a car
- Remember: in-memory storage clears when backend restarts

## 📁 Project Structure Details

```
backend/
├── src/main/java/com/carmanagement/
│   ├── BackendApplication.java          # Spring Boot main class
│   ├── config/
│   │   └── ServletConfig.java           # Servlet registration
│   ├── controller/
│   │   └── CarController.java           # REST endpoints
│   ├── dto/
│   │   └── FuelStatsResponse.java       # Response model
│   ├── model/
│   │   ├── Car.java                     # Car entity
│   │   └── FuelEntry.java               # Fuel entry entity
│   ├── service/
│   │   └── CarService.java              # Business logic
│   └── servlet/
│       └── FuelStatsServlet.java        # Manual servlet (mandatory)
└── pom.xml

cli-client/
├── src/main/java/com/carmanagement/cli/
│   └── CliApplication.java              # CLI main class with HttpClient
└── pom.xml
```

## 🎯 Requirements Met

- ✅ Backend with Spring Boot
- ✅ In-memory storage (Lists/Maps)
- ✅ All required REST endpoints
- ✅ Manual Java Servlet with explicit request handling
- ✅ Servlet reuses service layer
- ✅ Separate CLI module with HttpClient
- ✅ All required CLI commands
- ✅ Proper error handling (404, 400)
- ✅ Clean code structure and separation of concerns

## 📝 Notes

- Data is stored in-memory and will be lost when the backend stops
- No authentication or database required (as per requirements)
- Average consumption requires at least 2 fuel entries to calculate
- The servlet endpoint (`/servlet/fuel-stats`) demonstrates manual HTTP handling

## 👨‍💻 Author

Alia Teto

## 📄 License

This project is a technical assessment.