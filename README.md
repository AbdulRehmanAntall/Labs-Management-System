# Labs Management System (LMS)

A comprehensive Java-based Labs Management System designed to manage lab sections, schedules, instructors, teaching assistants, rooms, and timesheet entries. The system supports role-based access for Academic Officers, Attendants, Instructors, and Heads of Department (HOD) with full CRUD operations and reporting capabilities.

## Table of Contents

- [Features](#features)
- [Architecture](#architecture)
- [Class Diagram](#class-diagram)
- [Project Structure](#project-structure)
- [Setup Instructions](#setup-instructions)
- [Usage Guide](#usage-guide)
- [Role-Based Functionalities](#role-based-functionalities)
- [Data Persistence](#data-persistence)
- [Technologies Used](#technologies-used)

## Features

### Core Functionalities
- **Section Management**: Create, edit, and manage lab sections
- **Resource Assignment**: Assign instructors, TAs, rooms, and buildings to sections
- **Schedule Management**: Create and update weekly schedules for lab sections
- **Session Tracking**: Record actual session times and manage makeup sessions
- **Makeup Request System**: Instructors can submit makeup lab requests for approval
- **Timesheet Management**: Track actual hours, leaves, and makeup sessions
- **Comprehensive Reporting**: Generate weekly and semester reports with CSV export

### Role-Based Access
- **Academic Officer**: Full administrative control over sections, assignments, and approvals
- **Attendant**: View sections in assigned building, record session times, add makeup sessions
- **Instructor**: View assigned sections, submit makeup requests, track request status
- **HOD**: Generate comprehensive reports (weekly schedules, timesheets, semester summaries)

## Architecture

The system follows a **layered architecture** with clear separation of concerns:

```
┌─────────────────────────────────────────┐
│         Presentation Layer (CLI)        │
│              Main.java                   │
└─────────────────────────────────────────┘
                    │
┌─────────────────────────────────────────┐
│          Service Layer                   │
│  AcademicOfficerService                  │
│  AttendantService                        │
│  InstructorService                       │
│  HODReportService                        │
│  BaseService (abstract)                  │
└─────────────────────────────────────────┘
                    │
┌─────────────────────────────────────────┐
│          Model Layer                     │
│  Section, Course, Instructor, TA, etc.  │
└─────────────────────────────────────────┘
                    │
┌─────────────────────────────────────────┐
│          Storage Layer                   │
│  Database (Singleton)                    │
│  BinaryStore                             │
└─────────────────────────────────────────┘
```

### Design Patterns
- **Singleton Pattern**: `Database` class ensures single instance for in-memory storage
- **Service Layer Pattern**: Business logic separated into service classes
- **Repository Pattern**: `BinaryStore` handles data persistence
- **Inheritance**: `BaseService` provides common functionality to all services

## Class Diagram

```mermaid
classDiagram
    class Database {
        -List~Course~ courses
        -List~Section~ sections
        -List~Instructor~ instructors
        -List~TA~ tas
        -List~Room~ rooms
        -List~Building~ buildings
        -List~AcademicOfficer~ academicOfficers
        -List~HOD~ hods
        -List~Session~ sessions
        -List~TimeSheetEntry~ timeSheetEntries
        -List~Schedule~ schedules
        +getInstance() Database
        +getCourses() List~Course~
        +getSections() List~Section~
    }

    class Section {
        -String sectionId
        -Course course
        -Instructor instructor
        -List~TA~ taList
        -Room room
        -Schedule weeklySchedule
        -List~Session~ sessions
        +addSession(Session)
    }

    class Course {
        -String courseCode
        -String courseName
    }

    class Instructor {
        -String instructorId
        -String name
    }

    class TA {
        -String taId
        -String name
    }

    class Room {
        -String roomId
        -String roomNumber
        -Building building
    }

    class Building {
        -String buildingId
        -String name
        -String attendantName
        -List~Room~ rooms
        +addRoom(Room)
    }

    class Attendant {
        -String id
        -String name
        -Building building
    }

    class Schedule {
        -LocalDateTime expectedStart
        -LocalDateTime expectedEnd
    }

    class Session {
        -String sessionId
        -int weekNumber
        -LocalDateTime actualStart
        -LocalDateTime actualEnd
        -boolean isMakeup
    }

    class TimeSheetEntry {
        -String entryId
        -String sectionId
        -String sessionId
        -int weekNumber
        -LocalDateTime startTime
        -LocalDateTime endTime
        -boolean makeup
        -boolean leave
        -EntryStatus status
        -String requestedBy
        -String remarks
        +getDurationMinutes() long
    }

    class AcademicOfficer {
        -String name
    }

    class HOD {
        -String name
    }

    class BaseService {
        #Database db
        +requireSection(String) Section
        +requireCourse(String) Course
        +requireInstructor(String) Instructor
        +requireTA(String) TA
        +requireRoom(String) Room
        +requireBuilding(String) Building
        +persistAll()
    }

    class AcademicOfficerService {
        +createSection(...) Section
        +updateSection(...) Section
        +assignInstructor(...)
        +assignTAs(...)
        +assignRoomInBuilding(...)
        +updateWeeklySchedule(...)
        +getPendingMakeupEntries() List~TimeSheetEntry~
        +updateMakeupRequestStatus(...)
    }

    class AttendantService {
        +getSectionsForBuilding(String) List~Section~
        +recordActualTimes(...) Session
        +addMakeupSession(...) Session
    }

    class InstructorService {
        +getSectionsForInstructor(String) List~Section~
        +submitMakeupRequest(...) TimeSheetEntry
        +getRequestsForInstructor(String) List~TimeSheetEntry~
    }

    class HODReportService {
        +printWeeklyScheduleReport(...)
        +printWeeklyFilledTimeSheetReport(...)
        +printSemesterTimeSheetForSection(...)
    }

    class BinaryStore {
        +save(Serializable, String)
        +load(String) T
    }

    class ConsoleTableFormatter {
        +printTable(String, List~String~, List~List~String~~)
    }

    class CsvExporter {
        +export(String, List~String~, List~List~String~~)
    }

    %% Relationships
    Section "1" --> "1" Course
    Section "1" --> "1" Instructor
    Section "1" --> "*" TA
    Section "1" --> "1" Room
    Section "1" --> "1" Schedule
    Section "1" --> "*" Session
    Section "1" --> "*" TimeSheetEntry
    
    Room "1" --> "1" Building
    Building "1" --> "*" Room
    Attendant "1" --> "1" Building
    
    TimeSheetEntry "1" --> "0..1" Session
    
    Database "1" --> "*" Section
    Database "1" --> "*" Course
    Database "1" --> "*" Instructor
    Database "1" --> "*" TA
    Database "1" --> "*" Room
    Database "1" --> "*" Building
    Database "1" --> "*" AcademicOfficer
    Database "1" --> "*" HOD
    Database "1" --> "*" Session
    Database "1" --> "*" TimeSheetEntry
    Database "1" --> "*" Schedule
    
    AcademicOfficerService --|> BaseService
    AttendantService --|> BaseService
    InstructorService --|> BaseService
    HODReportService --|> BaseService
    
    BaseService --> Database
    AcademicOfficerService --> Section
    AttendantService --> Section
    InstructorService --> Section
    HODReportService --> Section
    HODReportService --> TimeSheetEntry
```

### Relationship Summary

1. **Section** has:
   - One `Course` (many-to-one)
   - One `Instructor` (many-to-one)
   - Multiple `TA`s (one-to-many)
   - One `Room` (many-to-one)
   - One `Schedule` (one-to-one)
   - Multiple `Session`s (one-to-many)
   - Multiple `TimeSheetEntry`s (one-to-many)

2. **Building** contains:
   - Multiple `Room`s (one-to-many)

3. **Room** belongs to:
   - One `Building` (many-to-one)

4. **Attendant** is assigned to:
   - One `Building` (many-to-one)

5. **TimeSheetEntry** can be linked to:
   - One `Session` (optional, one-to-one)

6. **Database** (Singleton) stores:
   - All entities as lists

7. **Service Classes** extend:
   - `BaseService` (inheritance)

## Project Structure

```
SDA-Project---Labs-Management-System/
│
├── src/
│   └── lms/
│       ├── Main.java                    # Entry point with CLI menus
│       │
│       ├── model/                       # Domain models
│       │   ├── AcademicOfficer.java
│       │   ├── Attendant.java
│       │   ├── Building.java
│       │   ├── Course.java
│       │   ├── HOD.java
│       │   ├── Instructor.java
│       │   ├── Room.java
│       │   ├── Schedule.java
│       │   ├── Section.java
│       │   ├── Session.java
│       │   ├── TA.java
│       │   └── TimeSheetEntry.java
│       │
│       ├── service/                      # Business logic layer
│       │   ├── BaseService.java         # Abstract base service
│       │   ├── AcademicOfficerService.java
│       │   ├── AttendantService.java
│       │   ├── InstructorService.java
│       │   └── HODReportService.java
│       │
│       ├── storage/                      # Data persistence
│       │   ├── Database.java            # Singleton in-memory database
│       │   └── BinaryStore.java         # Binary serialization utility
│       │
│       ├── util/                         # Utility classes
│       │   ├── ConsoleTableFormatter.java
│       │   └── CsvExporter.java
│       │
│       ├── seed/                         # Seed data
│       │   └── SeedData.java
│       │
│       └── testload/                     # Test utilities
│           └── TestLoad.java
│
├── *.bin                                 # Binary data files (generated)
└── README.md                             # This file
```

## Setup Instructions

### Prerequisites
- **Java Development Kit (JDK)**: Version 8 or higher
- **Java Runtime Environment (JRE)**: For running the application
- **Command Line Interface**: Terminal or Command Prompt

### Installation

1. **Clone or download the project**
   ```bash
   cd SDA-Project---Labs-Management-System
   ```

2. **Compile the project**
   ```bash
   # Windows (PowerShell)
   javac -d out src/lms/**/*.java
   
   # Linux/Mac
   javac -d out src/lms/**/*.java
   ```

3. **Run the application**
   ```bash
   # Windows
   java -cp out lms.Main
   
   # Linux/Mac
   java -cp out lms.Main
   ```

### First Run
- On first run, the system will automatically seed the database with sample data if no existing data files are found.
- Binary data files (`.bin`) will be created in the project root directory.

## Usage Guide

### Starting the Application

1. Run `Main.java` to start the Labs Management System
2. You'll see the main menu with role selection options

### Main Menu Options

```
=== Labs Management System ===
1. Academic Officer
2. Attendant
3. Instructor
4. HOD
0. Exit
```

### Navigation
- Select a role number to access role-specific menus
- Enter `0` to exit from any menu
- All changes are automatically persisted after each operation

## Role-Based Functionalities

### 1. Academic Officer

**Menu Options:**
- **Create Section**: Create a new lab section with course, instructor, TAs, room, and schedule
- **Edit Section**: Modify existing section details
- **Assign Instructor**: Assign or change instructor for a section
- **Assign TAs**: Assign multiple teaching assistants to a section
- **Assign Room/Building**: Assign a room within a specific building
- **Update Weekly Schedule**: Set or modify the weekly schedule for a section
- **View Sections**: Display all sections in a formatted table
- **Review Makeup Requests**: View and approve/reject instructor makeup requests

**Key Features:**
- Validation to prevent duplicate sections
- Automatic persistence after each operation
- Makeup request approval workflow

### 2. Attendant

**Menu Options:**
- **View Sections for Building**: List all sections in the attendant's assigned building
- **Record Actual Session Times**: Add actual start and end times for scheduled sessions
- **Add Makeup Session**: Record makeup sessions as additional TimeSheetEntries

**Key Features:**
- Building-specific section filtering
- Session time tracking
- Makeup session management

### 3. Instructor

**Menu Options:**
- **View Assigned Sections**: Display all sections assigned to the instructor
- **Submit Makeup Request**: Request a makeup lab session (requires approval)
- **View My Requests**: Track status of submitted makeup requests

**Key Features:**
- Makeup request submission with remarks
- Request status tracking (Pending, Approved, Rejected)
- Section assignment validation

### 4. HOD (Head of Department)

**Menu Options:**
- **Weekly Lab Schedule Report**: View all sections with schedules, locations, instructors, and TAs
- **Weekly Filled TimeSheet Report**: View all actual sessions grouped by week with hours and leaves
- **Semester TimeSheet Report**: Generate comprehensive report for a specific section including makeup labs

**Key Features:**
- Console table formatting for readable output
- CSV export functionality
- Comprehensive reporting with totals and summaries

## Data Persistence

### Storage Mechanism
- **In-Memory Storage**: All data is stored in the `Database` singleton during runtime
- **Binary Serialization**: Data is persisted to `.bin` files using Java's `ObjectOutputStream`
- **Automatic Persistence**: Changes are saved automatically after each operation

### Data Files
The following binary files are created/updated:
- `buildings.bin` - Building data
- `rooms.bin` - Room data
- `instructors.bin` - Instructor data
- `tas.bin` - Teaching Assistant data
- `courses.bin` - Course data
- `sections.bin` - Section data
- `sessions.bin` - Session data
- `aos.bin` - Academic Officer data
- `hods.bin` - HOD data
- `schedules.bin` - Schedule data
- `timesheets.bin` - TimeSheetEntry data

### Data Loading
- On application startup, all `.bin` files are loaded into memory
- If files don't exist, seed data is automatically generated
- All entities maintain their relationships after loading

## Technologies Used

- **Java**: Core programming language
- **Java Serialization**: For binary data persistence
- **Java Time API**: For date/time handling (`LocalDateTime`)
- **Java Streams API**: For data filtering and transformation
- **Command Line Interface**: For user interaction

## Design Principles

### SOLID Principles
- **Single Responsibility Principle (SRP)**: Each service class handles one specific role's operations
- **Open/Closed Principle**: BaseService provides extensible foundation
- **Liskov Substitution Principle**: All services can be used interchangeably through BaseService
- **Interface Segregation**: Focused service interfaces
- **Dependency Inversion**: Services depend on Database abstraction

### Additional Patterns
- **Separation of Concerns**: Clear separation between models, services, storage, and presentation
- **DRY (Don't Repeat Yourself)**: Common functionality in BaseService
- **Validation**: Input validation in service layer
- **Error Handling**: Meaningful error messages for invalid operations

## Future Enhancements

Potential improvements for future versions:
- Database integration (MySQL, PostgreSQL)
- Web-based UI
- Authentication and authorization system
- Email notifications for makeup requests
- Advanced reporting with charts and graphs
- Multi-semester support
- Export to PDF format
- Search and filter capabilities

## Contributing

This is an academic project. For modifications:
1. Maintain existing class relationships
2. Follow SOLID principles
3. Ensure all changes persist via BinaryStore
4. Add appropriate validation
5. Update documentation as needed

## License

This project is developed for academic purposes as part of the Software Design and Architecture course.

---

**Developed by**: Abdul Rehman Antall and Faizan Tanveer
**Version**: 1.0  
**Last Updated**: 2025
