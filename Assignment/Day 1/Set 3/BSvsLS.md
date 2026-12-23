# Day 1 – Set 3 – Task 1: Linear Search vs Binary Search for Patient Records

## 1. Problem Statement

Implement linear and binary search over 20,000 patient records keyed by patient ID; measure the time for 1,000 look-ups and explain the result.

## 2. Sample Input

**Patient Records:**

```text
Patient IDs: [1001, 1002, 1003, ..., 20998, 20999, 21000]

Total Records: 20,000
Number of Look-ups: 1,000
Search Target: 15000
```

Assumption: Patient IDs are sorted in ascending order before performing Binary Search.

## 3. Pseudocode

```text
START

SET patientIDs = sorted list of 20000 patient IDs
SET searchTargets = list of 1000 patient IDs

// Linear Search

SET linearStartTime = CURRENT TIME

FOR each target in searchTargets

    SET found = FALSE

    FOR i = 0 TO length(patientIDs) - 1

        IF patientIDs[i] = target
            SET found = TRUE
            BREAK
        END IF

    END FOR

END FOR

SET linearEndTime = CURRENT TIME
SET linearTime = linearEndTime - linearStartTime


// Binary Search

SET binaryStartTime = CURRENT TIME

FOR each target in searchTargets

    SET low = 0
    SET high = length(patientIDs) - 1
    SET found = FALSE

    WHILE low <= high

        SET mid = low + (high - low) / 2

        IF patientIDs[mid] = target
            SET found = TRUE
            BREAK

        ELSE IF patientIDs[mid] < target
            SET low = mid + 1

        ELSE
            SET high = mid - 1
        END IF

    END WHILE

END FOR

SET binaryEndTime = CURRENT TIME
SET binaryTime = binaryEndTime - binaryStartTime

PRINT "Linear Search Time:", linearTime
PRINT "Binary Search Time:", binaryTime

STOP
```

## 4. Expected Output

```text
Total Patient Records: 20000
Total Look-ups: 1000

Linear Search:
All 1000 look-ups completed.

Binary Search:
All 1000 look-ups completed.

Execution times:
Measured at runtime.
```

**Note:** Actual execution times depend on the computer, programming language, system load and search targets. Binary Search is expected to be faster for this sorted dataset.

## 5. Complexity Analysis

| Algorithm | Best Case | Average Case | Worst Case | Extra Space |
|---|---|---|---|---|
| Linear Search | O(1) | O(n) | O(n) | O(1) |
| Binary Search | O(1) | O(log n) | O(log n) | O(1) |

For 1,000 look-ups:

- Linear Search average: O(1000 × n)
- Binary Search average: O(1000 × log n)

Where n = 20,000 patient records.