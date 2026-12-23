# Day 1 – Set 3 – Task 3: HashSet for Detecting Double-Booked Appointments

## 1. Problem Statement

Detect double-booked slots (same patient and slot) with the most suitable data structure and explain why a list scan is not acceptable at this volume.
## 2. Sample Input

**Appointment Records:**

| Booking ID | Patient ID | Appointment Slot |
|---|---|---|
| B101 | P101 | 09:00 |
| B102 | P102 | 09:30 |
| B103 | P101 | 09:00 |
| B104 | P103 | 10:00 |
| B105 | P101 | 10:00 |
| B106 | P102 | 09:30 |

## 3. Pseudocode

```text
START

CREATE an empty HashSet

FOR each appointment in appointment records

    CREATE key using:
        Patient ID + Appointment Slot

    IF key exists in HashSet

        PRINT "Double Booking Detected:"
        PRINT appointment booking ID

    ELSE

        ADD key to HashSet
        PRINT "Booking Accepted:"
        PRINT appointment booking ID

    END IF

END FOR

STOP
```

## 4. Expected Output

```text
Booking Accepted: B101
Booking Accepted: B102
Double Booking Detected: B103
Booking Accepted: B104
Booking Accepted: B105
Double Booking Detected: B106
```

**Detected Double Bookings:**

| Booking ID | Patient ID | Appointment Slot |
|---|---|---|
| B103 | P101 | 09:00 |
| B106 | P102 | 09:30 |

## 5. Complexity Analysis

| Operation | Average Case | Worst Case |
|---|---|---|
| HashSet insertion | O(1) | O(n) |
| HashSet lookup | O(1) | O(n) |
| Detect duplicates for all bookings | O(n) | O(n²) |
| Extra Space | O(n) | O(n) |

Where n = Number of appointment records.