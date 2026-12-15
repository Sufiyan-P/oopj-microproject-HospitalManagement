# Hospital / Clinic Management System

**OOP with Java (1BCS302) · Micro-Project · Problem 69 (Advanced)**

A menu-driven, console-based Java application that lets hospital staff register patients, book doctor consultations, add laboratory tests, view appointments and calculate patient bills. It demonstrates **abstract classes, interfaces, exceptions and composition**.

## Student Details

| | |
|---|---|
| **Name** | Mohammed Sufiyan Y Patel |
| **USN** | 2BL25CS061 |
| **Roll No.** | 57 |
| **Class / Section** | 3rd Semester, Section A |
| **Batch** | A2 |
| **Course Instructor** | Prof. Pratap Solapur |
| **Department** | Computer Science and Engineering |
| **College** | B.L.D.E.A's V. P. Dr. P. G. Halakatti College of Engineering and Technology, Vijayapur |
| **Academic Year** | 2026-2027 |

## Features

- Register patients with ID, name, age and contact number (duplicate IDs are rejected).
- Book a consultation with a doctor for a given date and time; the same doctor cannot be booked twice for the same slot.
- Add laboratory tests to a patient's medical record.
- View an itemised bill with the total for any patient.
- List all registered patients and all appointments.
- Invalid input (unknown patient, bad date, wrong menu choice) shows a clear message and returns to the menu.

## OOP Concepts Used

| Concept | Where it appears |
|---|---|
| Abstract class | `HospitalService` holds the shared code, name and base charge; subclasses define their own charge and type |
| Interface | `MedicalService` defines `getServiceName()` and `getCharge()` for every billable service |
| Exceptions | `HospitalException` reports duplicate patients, missing patients and clashing appointment slots; `Main` catches errors and returns to the menu |
| Composition | `Hospital` contains patients, appointments and records; `MedicalRecord` contains services; `Appointment` joins a `Patient` and a `Consultation` |
| Inheritance and polymorphism | `Consultation` and `LaboratoryTest` extend `HospitalService` and override `getCharge()` and `getServiceType()` |
| Encapsulation | Private final fields with validation in constructors |

## Project Structure

```
oopj-microproject-HospitalManagement/
├── README.md
├── src/        Java source files
├── output/     Console output of the sample runs
└── report/     Hospital_Clinic_Management_Report.pdf
```

### Source files (`src/`)

| File | Purpose |
|---|---|
| `MedicalService.java` | Interface for billable services |
| `HospitalService.java` | Abstract base class implementing `MedicalService` |
| `Consultation.java` | Doctor consultation, charged at its base rate |
| `LaboratoryTest.java` | Laboratory test, base charge plus a Rs. 50 processing fee |
| `HospitalException.java` | Checked exception for invalid hospital operations |
| `Patient.java` | Patient details |
| `Appointment.java` | Links a patient, a consultation, a date and a time |
| `MedicalRecord.java` | A patient's list of services and their total charges |
| `Hospital.java` | Registration, booking, lookup and record updates |
| `Main.java` | Menu and console input/output |

## How to Compile and Run

Requires **JDK 8 or later**. Run these from the repository root.

**Windows PowerShell**

```powershell
$javaFiles = Get-ChildItem .\src -Filter *.java
javac $javaFiles.FullName
java -cp .\src Main
```

**Linux / macOS**

```bash
javac src/*.java
java -cp src Main
```

## Menu

```
1. Register patient   2. List patients   3. Book appointment
4. Add laboratory test   5. View bill   6. List appointments   0. Exit
```

## Built-in Sample Data

| Item | Details |
|---|---|
| Patient | `P1001` Asha Kumar, age 28 |
| Doctors | 1. Dr. Meera Rao (Rs. 500), 2. Dr. Arjun Shah (Rs. 650) |
| Laboratory tests | 1. Complete Blood Count (Rs. 350 + Rs. 50 fee = Rs. 400), 2. Blood Glucose (Rs. 200 + Rs. 50 fee = Rs. 250) |

## Sample Session

```
Choose an option: 3
Patient ID: P1001
Doctors: 1. Dr. Meera Rao (Rs. 500.0)   2. Dr. Arjun Shah (Rs. 650.0)
Choose doctor: 1
Date (YYYY-MM-DD): 2026-12-15
Time (HH:MM, 24-hour): 10:30
Appointment booked: A1 | 2026-12-15 10:30 | Asha Kumar with Dr. Meera Rao

Choose an option: 4
Patient ID: P1001
Tests: 1. Complete Blood Count (Rs. 400.0)   2. Blood Glucose (Rs. 250.0)
Choose test: 2
Laboratory test added to the patient's record.

Choose an option: 5
Patient ID: P1001

Bill for Asha Kumar (P1001)
  Doctor consultation            Rs. 500.00
  Blood Glucose                  Rs. 250.00
Total: Rs. 750.00
```

## Test Cases

| No. | Input / Condition | Expected | Result |
|---|---|---|---|
| 1 | Book consultation for P1001, add Blood Glucose test, view bill | Appointment booked, total Rs. 750.00 | Passed |
| 2 | View bill for unknown patient ID `P9999` | "No patient found with ID P9999." and the menu continues | Passed |
| 3 | Book appointment with invalid date text `bad-date` | Date error shown and the program returns to the menu | Passed |

## Report

The full micro-project report is in [`report/Hospital_Clinic_Management_Report.pdf`](report/Hospital_Clinic_Management_Report.pdf).

## AI Assistance

Anthropic Claude was used for an initial Java draft, and OpenAI ChatGPT/Codex was used to refine the implementation and draft the report. The student compiled and ran the reported sample flows and is responsible for understanding and explaining the submitted work.
