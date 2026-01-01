# ⚡ Quick Start Guide

## Prerequisites Check

```bash
java -version   # Should be 17+
mvn -version    # Should be 3.6+
```

## 1️⃣ Start Backend (Terminal 1)

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

✅ Server running at: http://localhost:8080

## 2️⃣ Build CLI (Terminal 2)

```bash
cd cli-client
mvn clean package
```

## 3️⃣ Test the System

### Create a car
```bash
java -cp target/cli-client-1.0.0.jar com.carmanagement.cli.CliApplication \
  create-car --brand Toyota --model Corolla --year 2018
```

### Add fuel entries
```bash
# First entry
java -cp target/cli-client-1.0.0.jar com.carmanagement.cli.CliApplication \
  add-fuel --carId 1 --liters 40 --price 52.5 --odometer 45000

# Second entry
java -cp target/cli-client-1.0.0.jar com.carmanagement.cli.CliApplication \
  add-fuel --carId 1 --liters 45 --price 59.0 --odometer 45600

# Third entry
java -cp target/cli-client-1.0.0.jar com.carmanagement.cli.CliApplication \
  add-fuel --carId 1 --liters 35 --price 43.5 --odometer 46100
```

### View statistics
```bash
java -cp target/cli-client-1.0.0.jar com.carmanagement.cli.CliApplication \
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

## 🎯 All Requirements Verified

- ✅ Backend REST API working
- ✅ CLI client communicating via HTTP
- ✅ Manual Servlet implementation functional
- ✅ Fuel statistics calculation correct
- ✅ Error handling (try with carId=999)

## 📚 Full Documentation

See [README.md] for complete documentation.