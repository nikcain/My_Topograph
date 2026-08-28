# Project Plan

MyTopograph: A map screen that overlays direct lines to locations selected from a database of predefined longitude and latitude points. Another screen allows you to select those locations as well as add new locations. The app will be built using Java and XML Views.

## Project Brief

# Project Brief: MyTopograph

MyTopograph is a location-bearing utility designed to provide immediate spatial orientation. The application overlays direct vector lines from the user's current GPS position to specific targets selected from a coordinate library, helping users visualize the direction of landmarks and points of interest.

## Features

- **Dynamic Vector Map**: An interactive map interface that draws direct lines-of-sight from the user's real-time position to selected target coordinates.
- **Location Library & Selection**: A management screen to browse a list of predefined longitude and latitude points, allowing users to toggle which locations appear on the map.
- **Custom Coordinate Entry**: A form-based interface to manually add new locations to the database by providing a name, latitude, and longitude.
- **Real-Time GPS Tracking**: High-accuracy positioning integration to ensure directional bearings remain accurate as the user moves.

## High-Level Technical Stack

- **Java**: The primary programming language for application logic and framework interaction.
- **XML-based Views & Material Design 3**: UI implementation using traditional Android Layout XMLs combined with the **Material Components for Android (M3)** library to achieve a vibrant, energetic aesthetic with full **Edge-to-Edge** support.
- **Android Jetpack Navigation Component**: A robust framework for managing Fragment-based navigation and screen transitions (View-based alternative to Navigation 3).
- **Google Maps SDK for Android**: Used for interactive map rendering and custom drawing of vector overlays between coordinates.
- **Room Persistence Library**: A necessary database layer to store, retrieve, and manage the collection of predefined and user-added geographic coordinates.
- **Google Play Services Location**: Provides high-accuracy real-time positioning data to drive the map's bearing vectors.
- **Java Concurrency (Executors/Threads)**: Used to handle background database operations and location updates without impacting UI performance.

## Implementation Steps
**Total Duration:** 20h 2m 25s

### Task_1_Setup_Core_Infrastructure: Configure the project for Java and XML development. Set up Room database for geographic locations, define the Jetpack Navigation graph with Fragments, and integrate the Google Maps SDK including API key configuration.
- **Status:** COMPLETED
- **Updates:** Converted project to Java/XML. Integrated Maps SDK, Room, and Navigation. Created Room entity/DAO, MainActivity.java with navigation, and placeholder fragments. Set up M3 theme and adaptive icon. Project builds.
- **Acceptance Criteria:**
  - Maps SDK and Room dependencies integrated
  - API_KEY configured in manifest
  - Room database and DAO for locations implemented
  - Navigation graph with Fragments defined in XML
  - Project builds successfully

### Task_2_Location_Management_UI: Develop the Location Library screen using XML and Java. Implement a list view for locations, a toggle mechanism for map visibility, and a form for adding custom coordinates.
- **Status:** COMPLETED
- **Updates:** Implemented LocationListFragment with RecyclerView and FAB. Created LocationListAdapter and Add Location dialog. Added logic to save and toggle locations in Room database using Java/XML. Supported M3 and Edge-to-Edge.
- **Acceptance Criteria:**
  - Location list displays data from Room database
  - Form successfully saves new locations to the database
  - Material 3 components used for all UI elements
  - UI supports vibrant color scheme and Edge-to-Edge
- **Duration:** 10h 1m 38s

### Task_3_Map_Implementation_GPS: Integrate Google Maps to display the user's current position and draw vector lines to selected targets. Implement real-time GPS tracking using Google Play Services.
- **Status:** COMPLETED
- **Updates:** Integrated Google Maps with real-time GPS tracking using FusedLocationProviderClient. Implemented dynamic drawing of Polylines from user location to selected targets from Room database. Handled runtime location permissions. UI updates lines automatically on location/data change.
- **Acceptance Criteria:**
  - Map displays user location with real-time updates
  - Vector lines are dynamically drawn between user and selected targets
  - Lines update correctly when the user moves
  - GPS permission handling is implemented
- **Duration:** 10h 47s

### Task_4_Final_Polish_Verification: Apply the final Material 3 energetic theme, create an adaptive app icon, and perform a comprehensive verification. Instruct critic_agent to verify application stability (no crashes), confirm alignment with user requirements, and report critical UI issues.
- **Status:** IN_PROGRESS
- **Acceptance Criteria:**
  - Adaptive app icon implemented
  - Energetic Material 3 theme applied for light and dark modes
  - Full Edge-to-Edge display functional
  - App does not crash and meets project brief requirements
  - Build pass
- **StartTime:** 2026-08-27 18:59:50 BST

