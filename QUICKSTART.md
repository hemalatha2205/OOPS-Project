# Quick Start Guide - RideSharing Application

## 🚀 Quick Demo Setup (3 Steps)

Since Maven is not globally installed, follow these simple steps:

### Option 1: Using Spring Boot Extension (Recommended)

1. **Open VS Code and install "Spring Boot Extension Pack"** (if not already installed)
   - Press `Ctrl+Shift+X` to open Extensions
   - Search for "Spring Boot Extension Pack"
   - Install it

2. **Run the Application**
   - Press `F5` or click "Run > Start Debugging"
   - OR right-click on `RideSharingApplication.java` and select "Run Java"

3. **Open Browser**
   - Navigate to: http://localhost:8080

### Option 2: Install Maven Manually

1. **Download Maven**
   - Go to: https://maven.apache.org/download.cgi
   - Download `apache-maven-3.9.5-bin.zip`
   - Extract to `C:\apache-maven-3.9.5`

2. **Add to PATH**
   - Open System Environment Variables
   - Add `C:\apache-maven-3.9.5\bin` to PATH
   - Restart PowerShell

3. **Build and Run**
   ```powershell
   cd f:\oops_project
   mvn clean install
   mvn spring-boot:run
   ```

### Option 3: Using Java Directly

1. **Ensure Java 17+ is installed**
   ```powershell
   java -version
   ```

2. **Run via IDE**
   - Open `src/main/java/com/ridesharing/RideSharingApplication.java`
   - Click the "Run" button in your IDE
   - Or use: `java -jar target/ridesharing-app-1.0.0.jar` (after building)

## 📋 Demo Checklist

Once the application is running:

- [ ] Open http://localhost:8080 in browser
- [ ] Navigate to "Riders" - See 3 pre-loaded riders
- [ ] Navigate to "Drivers" - See 3 pre-loaded drivers
- [ ] Go to "Book Ride" page
- [ ] Select "Vikram Patel" as rider
- [ ] Choose "Standard Ride"
- [ ] Keep default locations (Delhi coordinates)
- [ ] Click "Book Ride"
- [ ] Click "Start Ride" button
- [ ] Click "Complete Ride" button
- [ ] Navigate to "Analytics" to see updated earnings
- [ ] Check "Rides" page for completed ride history

## 🎯 Key Features to Demonstrate

1. **Factory Pattern** - Different ride types created dynamically
2. **Strategy Pattern** - Dynamic fare calculation with surge pricing
3. **Concurrent Booking** - Thread-safe driver allocation
4. **Java Streams** - Real-time analytics and data processing
5. **Custom Exception** - NoDriverAvailableException handling
6. **SOLID Principles** - Clean architecture throughout
7. **JUnit Tests** - Run tests with `mvn test`

## 🐛 Troubleshooting

**Port 8080 already in use?**
```powershell
# Change port in src/main/resources/application.properties
server.port=8081
```

**Database issues?**
- H2 is in-memory, automatically resets on restart
- Access H2 console at: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:ridesharingdb`
- Username: `sa`, Password: (empty)

**Java version issues?**
- Requires Java 17 or higher
- Check version: `java -version`
- Download from: https://adoptium.net/

## 📱 Application Features

| Feature | Endpoint | Description |
|---------|----------|-------------|
| View Riders | /riders | Manage rider accounts and wallets |
| View Drivers | /drivers | Manage driver profiles and availability |
| Book Ride | /book-ride | Create new rides with fare estimates |
| Ride History | /rides | View all completed rides |
| Analytics | /analytics | Driver earnings and statistics |

## 🎤 Presentation Flow

1. **Introduction** (2 min)
   - Show architecture diagram
   - Explain SOLID principles used

2. **Live Demo** (5 min)
   - Walk through complete booking flow
   - Show different ride types and pricing
   - Demonstrate surge pricing

3. **Technical Deep Dive** (3 min)
   - Show Factory Pattern code
   - Explain Strategy Pattern for fares
   - Demonstrate concurrent booking safety

4. **Testing & Quality** (2 min)
   - Run JUnit tests
   - Show code coverage
   - Explain exception handling

5. **Q&A** (3 min)

## 📞 Support

If you encounter any issues:
1. Check logs in `logs/ridesharing.log`
2. Verify H2 database connection
3. Ensure port 8080 is available
4. Confirm Java 17+ is installed

Good luck with your demo! 🎉
