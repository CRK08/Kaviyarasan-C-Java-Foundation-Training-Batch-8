# Day 1 – Set 3 – Task 5: Dynamic Programming – Maximum Number of Appointments

## 1. Problem Statement

Use dynamic programming to find the maximum number of appointments a doctor can attend in a shift given a set of overlapping time slots with different durations (greedy comparison expected).

## 2. Sample Input

**Appointment Records:**

| Appointment ID | Start Time | End Time |
|---|---|---|
| A1 | 09:00 | 11:00 |
| A2 | 09:00 | 10:00 |
| A3 | 10:00 | 12:00 |
| A4 | 11:00 | 12:00 |
| A5 | 12:00 | 14:00 |
| A6 | 13:00 | 15:00 |
| A7 | 14:00 | 16:00 |
| A8 | 15:00 | 17:00 |

**Doctor's Shift:** 09:00 AM – 05:00 PM

## 3. Pseudocode

```text
START

SET appointments = given appointment records

SORT appointments by end time

SET n = length(appointments)

// Find the last compatible appointment before each appointment

CREATE array p[n]

FOR i = 0 TO n - 1

    SET p[i] = 0

    FOR j = i - 1 DOWNTO 0

        IF appointments[j].endTime <= appointments[i].startTime
            SET p[i] = j + 1
            BREAK
        END IF

    END FOR

END FOR

// Dynamic Programming

CREATE array dp[n + 1]
SET dp[0] = 0

FOR i = 1 TO n

    SET include = 1 + dp[p[i - 1]]
    SET exclude = dp[i - 1]

    SET dp[i] = MAX(include, exclude)

END FOR

PRINT "Maximum Appointments:", dp[n]

// Greedy Approach

SET count = 0
SET lastEndTime = start of doctor's shift

FOR each appointment in sorted appointments

    IF appointment.startTime >= lastEndTime

        PRINT appointment ID
        INCREMENT count
        SET lastEndTime = appointment.endTime

    END IF

END FOR

PRINT "Greedy Maximum Appointments:", count

STOP
```

## 4. Expected Output

**Dynamic Programming Result:**

```text
Maximum Appointments: 4
```

**One Optimal Schedule:**

| Appointment ID | Start Time | End Time |
|---|---|---|
| A2 | 09:00 | 10:00 |
| A3 | 10:00 | 12:00 |
| A5 | 12:00 | 14:00 |
| A7 | 14:00 | 16:00 |

**Greedy Result:**

```text
Selected Appointments:
A2
A3
A5
A7

Greedy Maximum Appointments: 4
```

Both approaches find the maximum of 4 appointments.

## 5. Complexity Analysis

| Algorithm | Best Case | Average Case | Worst Case | Extra Space |
|---|---|---|---|---|
| Dynamic Programming | O(n²) | O(n²) | O(n²) | O(n) |
| Greedy | O(n log n) | O(n log n) | O(n log n) | O(n) |