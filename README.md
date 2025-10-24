# 🚗 RideSharing Application - Spring Boot

A modern, feature-rich ride-sharing application built with Spring Boot 3.x, inspired by Uber/Ola. This project demonstrates professional software engineering practices including SOLID principles, design patterns, concurrent programming, and responsive web UI.

## 🎯 Project Overview

This ride-sharing platform connects riders and drivers through an intuitive web interface, supporting multiple ride types, dynamic pricing, and real-time driver allocation with concurrent booking capabilities.

## ✨ Key Features

### Core Functionality
- **Multiple Ride Types**: Pool, Standard, and Luxury rides with different pricing
- **Dynamic Fare Calculation**: Distance-based pricing with surge multiplier
- **Smart Driver Assignment**: Automatic nearest available driver allocation
- **Concurrent Bookings**: Thread-safe ride allocation using Spring @Async
- **Wallet System**: Integrated payment processing with rider wallets
- **Real-time Analytics**: Driver earnings, ride statistics, and performance metrics

### Technical Highlights
- **SOLID Principles**: Maintainable and scalable architecture
- **Design Patterns**: 
  - Factory Pattern for ride creation
  - Strategy Pattern for fare calculation
  - Repository Pattern for data access
- **Java Streams**: Advanced data processing and filtering
- **Custom Exception Handling**: NoDriverAvailableException with global exception handling
- **File I/O Logging**: Persistent trip records
- **JUnit Testing**: Comprehensive test coverage for fare calculations

## 🏗️ Architecture

```
com.ridesharing/
├── config/          # Configuration and data initialization
├── controller/      # REST API and Web controllers
├── dto/             # Data Transfer Objects
├── exception/       # Custom exceptions and global handler
├── factory/         # Factory pattern implementation
├── model/           # JPA entities (Driver, Rider, Ride types)
├── repository/      # Spring Data JPA repositories
├── service/         # Business logic layer
└── strategy/        # Fare calculation strategies
```

## 🛠️ Technology Stack

- **Backend**: Spring Boot 3.2.1 (Java 17)
- **Database**: H2 (in-memory) - easily switchable to MySQL/PostgreSQL
- **ORM**: Spring Data JPA with Hibernate
- **Web UI**: Thymeleaf + HTML5 + CSS3 + JavaScript
- **Build Tool**: Maven
- **Testing**: JUnit 5, Mockito
- **Utilities**: Lombok, Spring DevTools

## 🚀 Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.8+

### Installation & Running

1. **Clone or navigate to project directory**
   ```bash
   cd f:\oops_project
   ```

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**
   - Web UI: http://localhost:8080
   - H2 Console: http://localhost:8080/h2-console
     - JDBC URL: `jdbc:h2:mem:ridesharingdb`
     - Username: `sa`
     - Password: (leave empty)

## 📱 Usage Guide

### Demo Workflow

1. **Start Application**: The app automatically initializes with 3 sample drivers and 3 sample riders

2. **View Riders**: Navigate to "Riders" page
   - Add new riders or add money to existing wallets
   - Sample rider: Vikram Patel (ID: 1) with ₹1000 wallet balance

3. **View Drivers**: Navigate to "Drivers" page
   - Add new drivers or toggle availability
   - Sample drivers are pre-positioned in Delhi area

4. **Book a Ride**: Navigate to "Book Ride" page
   - Select a rider (e.g., Vikram Patel)
   - Choose ride type:
     - **Pool**: ₹30 base + ₹8/km (economical)
     - **Standard**: ₹50 base + ₹12/km (regular)
     - **Luxury**: ₹100 base + ₹20/km (premium)
   - Enter pickup and drop locations (sample locations provided)
   - Optionally enable surge pricing (1.5x multiplier)
   - Click "Book Ride"
   - System automatically assigns nearest available driver
   - Start and complete the ride using action buttons

5. **View Rides**: Check all completed rides with details

6. **Analytics Dashboard**: View:
   - Total completed rides
   - Rides by type breakdown
   - Top earning drivers
   - Performance metrics

## 🎨 API Endpoints

### Riders
- `POST /api/riders` - Create new rider
- `GET /api/riders/{id}` - Get rider details
- `GET /api/riders` - List all riders
- `POST /api/riders/{id}/wallet/add` - Add money to wallet

### Drivers
- `POST /api/drivers` - Create new driver
- `GET /api/drivers/{id}` - Get driver details
- `GET /api/drivers` - List all drivers
- `GET /api/drivers/available` - Get available drivers
- `GET /api/drivers/top-earners` - Get top earning drivers
- `PUT /api/drivers/{id}/location` - Update driver location
- `PUT /api/drivers/{id}/availability` - Toggle availability

### Rides
- `POST /api/rides/request` - Request new ride (async)
- `PUT /api/rides/{id}/start` - Start ride
- `PUT /api/rides/{id}/complete` - Complete ride
- `GET /api/rides/rider/{id}` - Get rider's ride history
- `GET /api/rides/driver/{id}` - Get driver's ride history
- `GET /api/rides/completed` - Get all completed rides
- `GET /api/rides/analytics/by-type` - Rides grouped by type
- `GET /api/rides/analytics/driver-earnings` - Driver earnings summary
- `GET /api/rides/filter?minFare=X&maxFare=Y` - Filter rides by fare

## 🧪 Testing

Run tests:
```bash
mvn test
```

Test coverage includes:
- Fare calculation for all ride types
- Surge pricing application
- Ride completion flow
- Factory pattern validation
- Custom exception handling

## 📊 Design Patterns Demonstrated

### 1. Factory Pattern (RideFactory)
Creates appropriate ride objects based on type without exposing instantiation logic.

```java
Ride ride = rideFactory.createRide("STANDARD");
```

### 2. Strategy Pattern (FareCalculationStrategy)
Encapsulates fare calculation algorithms, allowing runtime selection.

```java
Double fare = fareCalculationStrategy.calculateFare(ride, distance, surgeActive);
```

### 3. Repository Pattern
Abstracts data access logic with Spring Data JPA repositories.

### 4. Builder Pattern (Lombok)
Fluent object construction for entities.

## 🔧 Configuration

Key configurations in `application.properties`:
- Server port: 8080
- Database: H2 in-memory (auto-configured)
- Logging: Console and file (`logs/ridesharing.log`)
- Async thread pool: 5-10 threads with 100 queue capacity

## 📈 Advanced Features

### Concurrent Booking Support
The system uses `@Async` annotation with `synchronized` methods to handle multiple simultaneous ride requests safely:

```java
@Async
public synchronized CompletableFuture<Ride> requestRide(...)
```

### Java Streams for Analytics
Leverages Stream API for efficient data processing:

```java
Map<Long, Double> earnings = rides.stream()
    .collect(Collectors.groupingBy(
        ride -> ride.getDriver().getId(),
        Collectors.summingDouble(Ride::getFare)
    ));
```

### Distance Calculation
Uses Haversine formula for accurate geographical distance calculation.

## 🎓 Learning Objectives Met

✅ Object-Oriented Programming with encapsulation  
✅ Abstract classes and polymorphism  
✅ Factory and Strategy design patterns  
✅ Custom exception handling  
✅ Spring Data JPA with relationships  
✅ RESTful API design  
✅ Concurrent programming with thread safety  
✅ Java 8+ Streams and functional programming  
✅ File I/O logging  
✅ Unit testing with JUnit and Mockito  
✅ Modern web UI development  
✅ SOLID principles adherence  

## 🎤 Demo Presentation Tips

1. **Start with Architecture**: Show the layered structure
2. **Demonstrate Live Booking**: Walk through complete ride lifecycle
3. **Highlight Concurrency**: Explain thread-safe allocation
4. **Show Design Patterns**: Factory and Strategy in action
5. **Display Analytics**: Real-time earnings and statistics
6. **Run Tests**: Demonstrate TDD approach
7. **Explain SOLID**: Point out specific implementations

## 📝 Future Enhancements

- Real-time tracking with WebSockets
- Payment gateway integration
- Rating and review system
- Push notifications
- Mobile app (React Native)
- Machine learning for demand prediction
- Multi-city support with geofencing

## 👥 Author

Developed for Project Expo - Modern Spring Boot Ride-Sharing Platform

## 📄 License

Educational Project - Free to use and modify

---

**Ready for Demo! 🎉**

Navigate to http://localhost:8080 after starting the application and explore all features!
