# ⚡ Quick Start Guide

## Prerequisites Check

```bash
java -version   # Should be 17+
mvn -version    # Should be 3.6+
```

## 1️⃣ Start Backend (Terminal 1)

```bash
cd backend
mvn spring-boot:run
```

✅ Server running at: http://localhost:8080  
📚 Swagger UI: http://localhost:8080/swagger-ui.html

## 2️⃣ Build CLI (Terminal 2)

```bash
cd cli-client
mvn clean package
```

## 3️⃣ Test the System

### Create a car
```bash
java -cp target/cli-client-1.0.0-jar-with-dependencies.jar com.carmanagement.cli.CliApplication \
  create-car --brand Toyota --model Corolla --year 2018
```

### Add fuel entries
```bash
# First entry
java -cp target/cli-client-1.0.0-jar-with-dependencies.jar com.carmanagement.cli.CliApplication \
  add-fuel --carId 1 --liters 40 --price 52.5 --odometer 45000

# Second entry
java -cp target/cli-client-1.0.0-jar-with-dependencies.jar com.carmanagement.cli.CliApplication \
  add-fuel --carId 1 --liters 45 --price 59.0 --odometer 45600

# Third entry
java -cp target/cli-client-1.0.0-jar-with-dependencies.jar com.carmanagement.cli.CliApplication \
  add-fuel --carId 1 --liters 35 --price 43.5 --odometer 46100
```

### View statistics
```bash
java -cp target/cli-client-1.0.0-jar-with-dependencies.jar com.carmanagement.cli.CliApplication \
  fuel-stats --carId 1
```

**Expected Output:**
```
Fuel Statistics:
Total fuel: 120.0 L
Total cost: 155.00
Average consumption: 10.9 L/100km
```

## 4️⃣ Test Manual Servlet

```bash
curl http://localhost:8080/servlet/fuel-stats?carId=1
```

## 5️⃣ Run Unit Tests

```bash
cd backend
mvn test
```

**Expected**: 24+ tests pass

## 🧪 Test Input Validation

```bash
# Try invalid year (should get friendly error)
curl -X POST http://localhost:8080/api/cars \
  -H "Content-Type: application/json" \
  -d '{"brand":"Toyota","model":"Corolla","year":1800}'

# Try negative liters (should get validation error)
curl -X POST http://localhost:8080/api/cars/1/fuel \
  -H "Content-Type: application/json" \
  -d '{"liters":-5,"price":50,"odometer":50000}'
```

## 📚 Full Documentation

See [README.md](README.md) for complete documentation.