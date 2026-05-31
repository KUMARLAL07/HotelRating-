# How to Run the Microservices REST API

This project consists of multiple Spring Boot microservices that need to be started in a specific order.

## Prerequisites

1. **Java 17** - All services require Java 17
2. **Maven** - For building and running the services
3. **MySQL Database** - Running on `localhost:3306`
   - Database name: `microservice`
   - Username: `root`
   - Password: `ashokit@123`

## Service Ports

- **Service Registry (Eureka Server)**: `8761`
- **Gateway Service**: `9090`
- **User Service**: `8081`
- **Hotel Service**: `8082`
- **Rating Service**: `8083`

## Step-by-Step Instructions

### Step 1: Start MySQL Database

Ensure MySQL is running and the database `microservice` exists:
```sql
CREATE DATABASE IF NOT EXISTS microservice;
```

### Step 2: Start Service Registry (Eureka Server)

**This must be started FIRST** as all other services register with it.

```powershell
cd ServiceRegitery\ServiceRegitery
mvnw.cmd spring-boot:run
```

Or using Maven directly:
```powershell
cd ServiceRegitery\ServiceRegitery
mvn spring-boot:run
```

**Verify**: Open http://localhost:8761 in your browser to see the Eureka dashboard.

### Step 3: Start Microservices

Start each service in **separate terminal windows**. The order doesn't matter for these, but they must be started after the Eureka Server.

#### User Service
```powershell
cd UserService(1)\UserService
mvnw.cmd spring-boot:run
```

#### Hotel Service
```powershell
cd HotelService\HotelService
mvnw.cmd spring-boot:run
```

#### Rating Service
```powershell
cd RatingService\RatingService
mvnw.cmd spring-boot:run
```

### Step 4: Start Gateway Service

**Start this LAST** after all microservices are running.

```powershell
cd gateway-service
mvnw.cmd spring-boot:run
```

## Quick Start (All Services)

You can also run all services using Maven in separate terminal windows:

**Terminal 1 - Eureka Server:**
```powershell
cd ServiceRegitery\ServiceRegitery && mvnw.cmd spring-boot:run
```

**Terminal 2 - User Service:**
```powershell
cd UserService(1)\UserService && mvnw.cmd spring-boot:run
```

**Terminal 3 - Hotel Service:**
```powershell
cd HotelService\HotelService && mvnw.cmd spring-boot:run
```

**Terminal 4 - Rating Service:**
```powershell
cd RatingService\RatingService && mvnw.cmd spring-boot:run
```

**Terminal 5 - Gateway Service:**
```powershell
cd gateway-service && mvnw.cmd spring-boot:run
```

## Verify Services are Running

1. **Eureka Dashboard**: http://localhost:8761
   - You should see all services registered here

2. **Gateway Service**: http://localhost:9090
   - This is your API gateway entry point

3. **Direct Service Access**:
   - User Service: http://localhost:8081
   - Hotel Service: http://localhost:8082
   - Rating Service: http://localhost:8083

## Using the API

Once all services are running, you can access the APIs through:
- **Gateway**: http://localhost:9090/{service-name}/...
- **Direct**: http://localhost:{port}/...

## Troubleshooting

1. **Port Already in Use**: Make sure no other application is using the ports (8761, 9090, 8081, 8082, 8083)

2. **Database Connection Error**: 
   - Verify MySQL is running
   - Check database credentials in `application.yml` files
   - Ensure database `microservice` exists

3. **Service Not Registering with Eureka**:
   - Make sure Eureka Server is running first
   - Check that services can reach http://localhost:8761

4. **Build Errors**: 
   - Run `mvn clean install` in each service directory first
   - Ensure Java 17 is installed and configured

## Alternative: Using IDE

You can also run each service from your IDE (IntelliJ IDEA, Eclipse, VS Code):
1. Open each service as a separate project/module
2. Run the main application class:
   - `ServiceRegiteryApplication.java`
   - `UserServiceApplication.java`
   - `HotelServiceApplication.java`
   - `RatingServiceApplication.java`
   - `GatewayServiceApplication.java`
