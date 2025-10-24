# 🎯 How to Run the Application

## ✅ Easiest Method: Using Your IDE (Recommended for Demo)

### Option 1: IntelliJ IDEA
1. Open the project folder `f:\oops_project` in IntelliJ IDEA
2. Wait for Maven dependencies to download (first time only)
3. Navigate to `src/main/java/com/ridesharing/RideSharingApplication.java`
4. Right-click on the file
5. Select **"Run 'RideSharingApplication'"**
6. Open browser: http://localhost:8080

### Option 2: VS Code with Java Extension
1. Open the project folder `f:\oops_project` in VS Code
2. Install "Extension Pack for Java" and "Spring Boot Extension Pack" (if not installed)
3. Open `src/main/java/com/ridesharing/RideSharingApplication.java`
4. Click the "Run" button that appears above the `main` method
5. Or press `F5`
6. Open browser: http://localhost:8080

### Option 3: Eclipse
1. Import project as Maven project
2. Right-click on project → Run As → Spring Boot App
3. Open browser: http://localhost:8080

---

## 🔧 Alternative: Install Maven (If You Want)

### Windows
1. Download Maven from: https://maven.apache.org/download.cgi
2. Extract to `C:\apache-maven-3.9.5`
3. Add to System PATH:
   - Open "Environment Variables"
   - Edit "Path" variable
   - Add: `C:\apache-maven-3.9.5\bin`
4. Restart terminal and verify: `mvn -version`

### Then Run:
```powershell
cd f:\oops_project
mvn clean install
mvn spring-boot:run
```

---

## 🐛 Troubleshooting

### Problem: "Port 8080 already in use"
**Solution:** Change port in `src/main/resources/application.properties`
```properties
server.port=8081
```

### Problem: "Cannot resolve dependencies"
**Solution:** 
- Ensure internet connection is active
- Delete `.m2/repository` folder and retry
- Or let your IDE re-download dependencies

### Problem: Java version mismatch
**Solution:**
- Project requires Java 17+
- You have Java 22 installed ✅
- Should work fine!

### Problem: Database connection error
**Solution:**
- H2 is in-memory, no setup needed
- If issues persist, check console logs
- Try restarting the application

---

## 📝 What Happens When You Start?

1. **Spring Boot starts** (~10-15 seconds first time)
2. **H2 database initializes** (in-memory)
3. **Sample data loads:**
   - 3 Riders (Vikram, Neha, Arjun)
   - 3 Drivers (Rajesh, Amit, Priya)
4. **Application ready at:** http://localhost:8080
5. **Console shows:** "Started RideSharingApplication in X seconds"

---

## 🎯 Verify It's Working

Once started, you should see in console:
```
Started RideSharingApplication in 12.345 seconds
Initializing sample data...
Created 3 drivers and 3 riders
Sample data initialized successfully!
```

Then visit: http://localhost:8080/riders

You should see a beautiful UI with 3 pre-loaded riders! 🎉

---

## 📊 Access Points

Once running:
- **Main UI:** http://localhost:8080
- **Riders Page:** http://localhost:8080/riders
- **Drivers Page:** http://localhost:8080/drivers
- **Book Ride:** http://localhost:8080/book-ride
- **Rides History:** http://localhost:8080/rides
- **Analytics:** http://localhost:8080/analytics
- **H2 Console:** http://localhost:8080/h2-console
- **API Docs:** You can test APIs using Postman or curl

---

## 🚀 Quick Test After Starting

1. Open http://localhost:8080/riders
2. You should see 3 riders with wallets
3. Click "Add Rider" and create a test rider
4. If this works, everything is ready! ✅

---

## 💡 Pro Tip for Tomorrow's Demo

**Before the presentation:**
1. Start the application 5 minutes early
2. Open all pages in separate browser tabs
3. Have your IDE open with key files
4. Test booking one ride to ensure everything works
5. Check the analytics page to see data

**During the demo:**
- Keep the application running
- Don't restart unless absolutely necessary
- Have backup screenshots (just in case)

---

## 📞 Still Having Issues?

Check these files for help:
- `QUICKSTART.md` - Quick setup guide
- `README.md` - Complete documentation
- `DEMO_SCRIPT.md` - Presentation guide
- `PROJECT_STRUCTURE.md` - Architecture details

Or check the logs:
- Console output in your IDE
- `logs/ridesharing.log` file (if created)

---

**You're all set! Good luck with your demo tomorrow! 🎉**

The application is demo-ready with:
- ✅ 30+ Java classes
- ✅ 5 Beautiful UI pages
- ✅ All design patterns implemented
- ✅ Sample data pre-loaded
- ✅ JUnit tests ready
- ✅ Complete documentation

**Just run it and show it off! 🚀**
