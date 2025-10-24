# 🎯 HOW TO BOOK A RIDE - STEP BY STEP

## ⚠️ IMPORTANT: Driver Must Be Online First!

### Step 1: Set Driver Online (Browser 1)
1. Open http://localhost:8080
2. Login as **driver1** / **driver123**
3. **Click the status button** to toggle from OFFLINE (gray) to **ONLINE (green)**
4. The button should now say "🟢 Online"
5. Leave this browser window open

### Step 2: Book Ride as Customer (Browser 2)
1. Open http://localhost:8080 in a **different browser** (or incognito)
2. Login as **customer1** / **customer123**
3. You'll see the map dashboard
4. **Option A: Use Current Location**
   - Click "Use Current Location" button
   - Allow browser to access location
   - A green marker appears
   
   **Option B: Search Address**
   - Type an address in "Pickup Location" box
   - Click search result
   - A green marker appears

5. **Select Drop-off Location:**
   - Click anywhere on the map for drop-off
   - A red marker appears
   - Distance and fare automatically calculate

6. **Choose Ride Type:**
   - Select "Standard Ride" (or Pool/Luxury)
   - Fare amount shows below

7. **Book the Ride:**
   - Click "Book Ride" button
   - Wait for confirmation message
   - Should see: "Ride booked successfully!"

### Step 3: Complete Ride (Switch Back to Driver Browser)
1. Go back to Browser 1 (driver dashboard)
2. Refresh the page
3. You should see the assigned ride in "Your Assigned Rides"
4. Click **"Start Ride"** button
5. Click **"Complete Ride"** button
6. Earnings will update!

---

## 🚨 Troubleshooting:

### Error: "Error booking ride. Please make sure a driver is online"
**Solution:** 
- Go to driver dashboard (Browser 1)
- Make sure status button shows "🟢 Online" (green)
- If it says "⚫ Offline", click it to go online

### Error: "Cannot read properties of undefined"
**Solution:** This is now fixed! Just refresh the page and try again.

### Map doesn't load
**Solution:** 
- Check your internet connection (map uses OpenStreetMap)
- Wait a few seconds for map tiles to load

### Current location doesn't work
**Solution:** 
- Click "Allow" when browser asks for location
- Or just click on map to select location manually
- Or search for an address

---

## 📋 Quick Test Script:

**Browser 1 (Driver):**
```
1. Login: driver1 / driver123
2. Click status → Go ONLINE (green)
3. Wait for ride assignment
```

**Browser 2 (Customer):**
```
1. Login: customer1 / customer123
2. Click anywhere on map (pickup)
3. Click another spot (drop-off)
4. Select "Standard Ride"
5. Click "Book Ride"
6. ✅ Success!
```

**Browser 1 (Driver) - Complete:**
```
1. Refresh page
2. See assigned ride
3. Click "Start Ride"
4. Click "Complete Ride"
5. ✅ Ride complete!
```

---

## ✨ Demo Tip:
Always have at least one driver online BEFORE customers try to book rides!
