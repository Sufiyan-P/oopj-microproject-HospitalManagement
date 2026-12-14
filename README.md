# Hospital / Clinic Management — OOP with Java

**Assigned statement:** 69 — Hospital / Clinic Management  
**Difficulty:** Advanced  
**Course:** 1BCS302  
**Team:** Individual submission (one student)

## Team details

| Student | USN | GitHub username |
|---|---|---|
| MohammedSufiyan Y Patel | 2BL25CS061 | Sufiyan-P |

Course code is not included in the assignment screenshot provided; add it if required by your instructor.

## Problem statement

Create a console-based hospital and clinic management program. Staff can register patients, book doctor appointments, record laboratory tests, view a patient's service bill, and list appointments. The program demonstrates abstract classes, interfaces, exceptions, and composition through a small, understandable object-oriented design.

## Objectives

- Store patient and appointment information in clear domain classes.
- Use an abstract service class and an interface for different billable services.
- Use composition to connect a hospital to patient records and appointments.
- Prevent invalid registrations, duplicate appointments, and unknown patient lookups with exceptions.
- Provide a menu-driven console interface and readable bill totals.

## OOP concepts and where they appear

| Concept | Where it appears |
|---|---|
| Interface | `MedicalService.java` defines the common service name and charge operations. `HospitalService` implements it. |
| Abstract class | `HospitalService.java` shares service code, name, and base charge; subclasses provide their charge calculation. |
| Inheritance and overriding | `Consultation.java` and `LaboratoryTest.java` extend `HospitalService` and override `getCharge()` and `getServiceType()`. |
| Polymorphism | `MedicalRecord.java` stores both kinds of service as `MedicalService` values and totals their charges. |
| Composition | `Hospital.java` owns patient, appointment, and medical record collections. `MedicalRecord.java` contains the services for one patient. `Appointment.java` joins a patient and consultation. |
| Encapsulation | Domain classes keep fields private and expose getters. |
| Exceptions | `HospitalException.java` represents expected hospital-operation errors; `Hospital.java` uses it for duplicate registration, missing patients, and conflicting appointments. `Main.java` catches and explains errors. |

## Main classes

- `Main` — menu and console input.
- `Hospital` — patient registration, appointment booking, and medical-record lookup.
- `Patient` — patient details.
- `Appointment` — scheduled doctor visit.
- `MedicalRecord` — services and bill total for a patient.
- `MedicalService`, `HospitalService`, `Consultation`, `LaboratoryTest` — billable services and their OOP hierarchy.
- `HospitalException` — checked exception for invalid operations.

## Requirements

- Java JDK 8 or later.
- A terminal such as PowerShell or Command Prompt.

## Compile and run

In Windows PowerShell, first make sure the terminal is at the repository root (the folder containing `src`, `output`, `report`, and `README.md`). Compile and run with:

```text
$javaFiles = Get-ChildItem .\src -Filter *.java
javac $javaFiles.FullName
java -cp .\src Main
```

The `Get-ChildItem` command passes each Java source file to the compiler explicitly, which avoids PowerShell wildcard handling problems. These commands work when `javac` and `java` are available on PATH. Generated `.class` files are excluded by `.gitignore`.

## Using the program

The program starts with a sample patient `P1001` (Asha Kumar). Use the menu to register another patient, book an appointment, add a test, view a bill, or list appointments. Dates use `YYYY-MM-DD`; times use 24-hour `HH:MM` format. The data is held in memory and resets when the program exits.

## Sample data and output

Two doctors and two laboratory tests are available in `Main.java`. Laboratory tests include a sample-processing fee of Rs. 50. See [`output/sample-output.txt`](output/sample-output.txt) for a representative session.

## Repository submission checklist

- Keep Java sources in `src/`, console output in `output/`, and the final report PDF in `report/`.
- Create a **public** repository named `oopj-microproject-<teamnumber>`.
- Add the teammate and instructor as collaborators as specified by the assignment.
- Make several meaningful commits from your own GitHub account; do not upload everything in one final commit.
- Submit the repository URL on the course portal before the deadline.

## Possible extension

Persist patient and appointment data to a file or database so records remain available after restarting the program.
