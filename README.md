# Car Management & Fuel Tracking System

A car management system with Spring Boot REST API backend and Java CLI client for tracking vehicles and fuel consumption.

## 🎯 Features

### Backend (Spring Boot)
- ✅ REST API with comprehensive input validation
- ✅ Thread-safe in-memory storage (ConcurrentHashMap, AtomicLong)
- ✅ Manual Java Servlet implementation for fuel statistics
- ✅ Standardized error handling (JSON error responses)
- ✅ Odometer sequence validation
- ✅ Interactive Swagger/OpenAPI documentation
- ✅ 24+ unit tests (service & controller layers)

### CLI Client
- ✅ Standalone Java application using HttpClient
- ✅ Client-side input validation with user-friendly error messages
- ✅ Commands: create car, add fuel entry, view statistics

---

## 🚀 Quick Start

### Prerequisites
- Java JDK 17+
- Maven 3.6+

### 1. Clone the Repository

```bash
git clone https://github.com/Tetoalia/car-management-system
cd car-management-system
```

### 2. Start the Backend

```bash
cd backend
mvn spring-boot:run
```

Server runs at **http://localhost:8080**

**Access Swagger UI**: http://localhost:8080/swagger-ui.html

### 3. Build the CLI Client

Open a new terminal:

```bash
cd cli-client
mvn clean package
```

### 4. Use the CLI

```bash
# Create a car
java -cp target/cli-client-1.0.0-jar-with-dependencies.jar com.carmanagement.cli.CliApplication \
create-car --brand Toyota --model Corolla --year 2018

# Add fuel entry
java -cp target/cli-client-1.0.0-jar-with-dependencies.jar com.carmanagement.cli.CliApplication \
  add-fuel --carId 1 --liters 40 --price 52.5 --odometer 45000

# View statistics
java -cp target/cli-client-1.0.0-jar-with-dependencies.jar com.carmanagement.cli.CliApplication \
  fuel-stats --carId 1
```

---

## 📡 API Endpoints

### REST API

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/cars` | Create car |
| GET | `/api/cars` | List all cars |
| POST | `/api/cars/{id}/fuel` | Add fuel entry |
| GET | `/api/cars/{id}/fuel/stats` | Get statistics |

### Manual Servlet

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/servlet/fuel-stats?carId={id}` | Get fuel stats (manual servlet) |

### Example Requests

```bash
# Create a car
curl -X POST http://localhost:8080/api/cars \
  -H "Content-Type: application/json" \
  -d '{"brand":"Honda","model":"Civic","year":2020}'

# Add fuel
curl -X POST http://localhost:8080/api/cars/1/fuel \
  -H "Content-Type: application/json" \
  -d '{"liters":45,"price":60,"odometer":50000}'

# Get statistics
curl http://localhost:8080/api/cars/1/fuel/stats
```

---

## 🧪 Testing

### Run Unit Tests

```bash
cd backend
mvn test
```

**Test Coverage**: 24+ tests covering service and controller layers

### Test Input Validation

```bash
# Invalid year
curl -X POST http://localhost:8080/api/cars \
  -H "Content-Type: application/json" \
  -d '{"brand":"Toyota","model":"Corolla","year":1800}'

# Response: 400 Bad Request
# {"error":"Year must be between 1900 and 2100","status":400,"timestamp":"..."}
```

---

## 🔍 Implementation Highlights

### Thread Safety
- `ConcurrentHashMap` for car storage
- `AtomicLong` for thread-safe ID generation
- Synchronized lists for fuel entries

### Input Validation
- Brand/model: not null or empty
- Year: 1900-2100 range
- Liters, price, odometer: must be > 0
- Odometer sequence: new reading must be greater than previous

### Error Handling
All endpoints return standardized JSON errors:
```json
{
  "error": "Error message",
  "status": 404,
  "timestamp": "2026-01-02T14:30:00"
}
```

### Fuel Calculation
```
Average Consumption (L/100km) = (Total Liters / Distance Traveled) × 100
Distance = Max Odometer - Min Odometer
```

### Manual Servlet
`FuelStatsServlet` demonstrates:
- Extending `HttpServlet` and overriding `doGet`
- Manual query parameter parsing
- Explicit `Content-Type` and status codes
- Reusing service layer logic

---

## 📁 Project Structure

```
backend/
├── src/main/java/co