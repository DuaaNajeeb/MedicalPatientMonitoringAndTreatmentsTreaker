# 🏥 Medical Patient Monitoring and Treatment Tracker

A robust, Java-based system designed to efficiently manage patient medical records, track health conditions, log treatments, and generate comprehensive medical reports. This project is built to demonstrate custom data structure implementation without relying on built-in Java Collections.

---

## 📌 Project Overview

The primary objective of this project is to model a real-world healthcare tracking system while implementing a **Dummy Doubly Circular Linked List (`DCDoubleLinkedList`)** from scratch. 

The system provides an intuitive interface for healthcare providers to:
- Add, update, search, and delete patient records.
- Track medical conditions, symptoms, treatments, and prescribed medications.
- Generate specialized medical reports (Condition Reports, Medication Adherence, Treatment Patient Reports).

---

## 🛠️ Key Data Structures & Architecture

* **`DCDoubleLinkedList`**: Custom Implementation of a **Dummy Doubly Circular Linked List**.
  * Utilizes a **Dummy (Sentinel) Node** to simplify edge cases during insertions, deletions, and list operations.
  * Bidirectional navigation via `next` and `prev` pointers.
  * Circular structure linking the tail back to the head (dummy node).
* **`Node` / `PatientNode`**: Custom nodes encapsulating patient profiles, medical attributes, and pointers.
* **JavaFX GUI**: Modern GUI layout styled with `application.css` for enhanced UX.

---

## ✨ Features & Functionalities

### 1. 👤 Patient Management
* **Add Patient (`AddPantients.java`)**: Register new patients with complete demographic and baseline health details.
* **View & Search (`ViewPatient.java`)**: Search and retrieve full medical records of individual patients.
* **Update & Delete**: Easily modify patient information or purge records upon discharge.

### 2. 🩺 Condition & Treatment Tracking
* **Condition Management (`Condition.java`, `Symptoms.java`)**: Log active medical conditions and associated symptoms for each patient.
* **Treatment & Medication (`Treatments.java`, `Medications.java`)**: Assign and manage treatment plans, dosage, and medication regimens.

### 3. 📊 Reports & Diagnostics
* **Condition Diagnostics (`ConditionReport.java`, `ViewAllPatientsWithaSpecificCondition.java`)**: Filter and group patients sharing specific diagnoses or medical conditions.
* **Medication Adherence (`MedicationAdherenceReport.java`)**: Track patient compliance with prescribed medications.
* **Treatment Analysis (`TreatmentsPatientReport.java`)**: Generate reports detailing ongoing vs. completed treatments.

---

## 📂 Project Structure

```text
src/
└── application/
    ├── AddPantients.java                     # GUI for adding new patients
    ├── Condition.java                        # Condition domain model
    ├── ConditionReport.java                  # Condition reporting module
    ├── DCDoubleLinkedList.java               # Custom Dummy Doubly Circular Linked List implementation
    ├── Main.java                             # Application entry point
    ├── MainDashboard.java                    # Main navigation dashboard
    ├── MedicationAdherenceReport.java        # Adherence report generator
    ├── Medications.java                      # Medication domain model
    ├── Node.java                             # Base node structure
    ├── PatientNode.java                      # Specialized node for patient entities
    ├── Report.java                           # Base report interface/class
    ├── Symptoms.java                         # Symptoms entity model
    ├── Treatments.java                       # Treatment details entity
    ├── TreatmentsPatientReport.java          # Patient treatment reporting module
    ├── ViewAllPatientsWithaSpecificCondition.java # Query GUI by condition
    ├── ViewPatient.java                      # View specific patient profile
    └── application.css                       # Application styling
