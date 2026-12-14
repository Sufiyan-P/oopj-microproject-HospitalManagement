# Hospital / Clinic Management System
## OOP with Java — Micro Project Report

**Assigned statement:** 69 — Hospital / Clinic Management  
**Course code:** 1BCS302  
**Team:** Individual submission (one student)  
**Date:** 14 December 2026

### Team members

| Name | USN | GitHub username |
|---|---|---|
| MohammedSufiyan Y Patel | 2BL25CS061 | Sufiyan-P |

<!--PAGEBREAK-->

## 1. Problem statement and objectives

Hospitals need a simple way to keep patient details, schedule consultations, record tests, and calculate charges. This project implements a small menu-driven console program for those tasks. It is intended as an educational model and uses sample in-memory data rather than real patient records.

The objectives are to register patients with validated details, book appointments with available doctors, prevent a doctor from receiving two appointments at the same date and time, add laboratory services to a patient's record, calculate a bill, and demonstrate the assigned object-oriented concepts in working Java code.

## 2. Concepts used

| OOP concept | Implementation |
|---|---|
| Interface | `MedicalService` specifies `getServiceName()` and `getCharge()` for billable services. |
| Abstract class | `HospitalService` stores common service fields and leaves charge/type details to concrete subclasses. |
| Inheritance | `Consultation` and `LaboratoryTest` extend `HospitalService`. |
| Method overriding | Each concrete service provides its own `getCharge()` and `getServiceType()` implementation. A laboratory test adds a Rs. 50 processing fee; a consultation uses its base charge. |
| Runtime polymorphism | `MedicalRecord` keeps a collection of `MedicalService`; billing invokes each concrete service's overridden charge method. |
| Composition | `Hospital` owns collections of patients, appointments, and patient medical records. A `MedicalRecord` owns a list of services. `Appointment` associates a patient with a consultation. |
| Encapsulation | Fields in `Patient`, `Appointment`, and service classes are private and accessed through methods. |
| Exception handling | `HospitalException` reports invalid business operations. `Main` catches expected hospital and input-validation errors and prints a message instead of terminating abruptly. |

## 3. Class design

`Main` presents the console menu and accepts user input. It calls the `Hospital` class to perform the operations. `Hospital` maintains the registered patients, appointments, and medical records. A `Patient` contains an ID, name, age, and contact number. Each `Appointment` stores its ID, patient, consultation, date, and time. A `MedicalRecord` belongs to one patient and contains that patient's billable services.

The billing hierarchy starts with the `MedicalService` interface. The abstract `HospitalService` class implements the common data and validation for a service. `Consultation` and `LaboratoryTest` specialize it with their own charge rules. This design allows the bill to total different service types through the same interface.

### Relationships

```text
MedicalService (interface)
        ^
        | implements
HospitalService (abstract)
        ^                  ^
        |                  |
Consultation        LaboratoryTest

Hospital ---owns---> Patient records, Appointments, MedicalRecords
MedicalRecord ---contains---> MedicalService items
Appointment ---associates---> Patient + Consultation
```

## 4. Source code

The complete commented Java source is in the repository's `src/` directory. The main files are:

- `Main.java` — menu, sample records, input, and error messages.
- `Hospital.java` — registration, booking, duplicate-slot checks, and lookups.
- `Patient.java`, `Appointment.java`, `MedicalRecord.java` — the core domain model.
- `MedicalService.java`, `HospitalService.java`, `Consultation.java`, `LaboratoryTest.java` — service contract, shared abstract behavior, and charge rules.
- `HospitalException.java` — checked business-operation exception.

## 5. Compile and run

Use JDK 8 or later. In Windows PowerShell, from the repository root (the folder containing `src/`), compile and launch:

```text
$javaFiles = Get-ChildItem .\src -Filter *.java
javac $javaFiles.FullName
java -cp .\src Main
```

The application starts with sample patient `P1001` (Asha Kumar), two doctors, and two laboratory tests. The user can choose a menu operation, enter a patient ID, and view recorded services and a total in rupees. Example output is included in `output/sample-output.txt`.

## 6. Sample cases and error handling

**Normal case:** Book a consultation for patient `P1001`, add a laboratory test, and view the bill. The bill totals the consultation and test charges using each service's implementation of `getCharge()`.

**Unknown patient case:** Enter an ID that has not been registered when booking or viewing a bill. `Hospital` throws `HospitalException`, and the menu displays a clear error message while continuing to run.

**Conflicting appointment case:** Book the same doctor at the same date and time twice. The second booking is rejected with a message that the doctor already has an appointment at that time.

**Invalid input case:** A non-numeric menu choice is rejected and the program asks for a whole number. Invalid dates or times are handled by the menu's input-validation catch path.

### Operation flow

When registering, the menu collects an ID, name, age, and contact number. `Patient` checks the required fields and age range before `Hospital` adds the patient and creates an empty medical record. The program refuses a repeated patient ID so that each record can be looked up unambiguously.

For an appointment, the user chooses a registered patient, a doctor, a date, and a time. `Hospital` checks the requested doctor and time against the appointments already stored. Only after the conflict check passes does it create the `Appointment` and record the consultation charge in that patient's medical record.

When a laboratory test is selected, `Hospital` first confirms that the patient exists and then adds the chosen test to the same record. The bill view iterates over the services and calls the shared `getCharge()` operation. Java dispatches that call to the correct service implementation, then the record displays the sum.

### Example charge calculation

If patient P1001 books a consultation with Dr. Meera Rao for Rs. 500 and receives a Blood Glucose test with a base charge of Rs. 200, the test's Rs. 50 processing fee makes its billed charge Rs. 250. The record therefore displays Rs. 500 + Rs. 250 = Rs. 750. This illustrates why the bill uses the interface method instead of assuming that every service has the same formula.

### Input and business rules

- Patient ID and name must not be blank; age must be from 0 through 125.
- A patient ID can be registered only once.
- An appointment needs a patient, doctor, date, and time.
- A doctor cannot be booked twice for the same date and time; different doctors may have appointments at the same time.
- A bill can be viewed only for a registered patient.
- Invalid menu numbers, date formats, and time formats are reported to the user without silently creating an appointment.

These rules are deliberately small enough to explain during a viva. The program does not claim to model every hospital policy, such as doctor availability by weekday or emergency prioritization.

### Design choices and limitations

The project uses `ArrayList` and `LinkedHashMap` because the sample data is small and in-memory collections keep this introductory program self-contained. The map provides direct lookup by patient ID, while lists preserve appointment and service order. The application starts with one sample patient and a fixed catalog of two doctors and two tests so that its main actions can be demonstrated immediately.

Data is not saved when the program exits. There is no login system, database, insurance handling, or medical diagnosis. Contact details and all names in the demonstration are sample values. A real deployment would need secure storage, access control, privacy safeguards, and careful validation beyond this classroom example.

## 7. Learning outcome

This project connects the OOP ideas to a familiar workflow. The abstract class avoids repeating common service fields, the interface lets billing handle multiple service types uniformly, composition gives the hospital ownership of its records and appointments, and checked exceptions keep business errors visible at the point where the menu can explain them. A useful future extension would persist records to a file or database and add tests for appointment conflicts and billing totals.

## 8. Conclusion and possible extension

The project demonstrates the assigned concepts in a connected hospital workflow: abstract service types, a shared interface, composition between hospital records and their parts, and exceptions for invalid operations. A useful next extension would store records in a file or database so that data survives after the program closes. The current program deliberately keeps only sample data in memory and is not intended for real clinical use.

---

**Before submission:** add the course code if required by your instructor.
