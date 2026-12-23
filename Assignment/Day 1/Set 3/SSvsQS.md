# Day 1 – Set 3 – Task 2: Selection Sort vs Quick Sort for Appointment Scheduling

## 1. Problem Statement

Sort the day's appointments by urgency level and then by arrival time using selection sort and quick sort; compare the number of swaps and the running time.

## 2. Sample Input

**Appointment Records:**

| Patient ID | Urgency Level | Arrival Time |
|---|---:|---|
| P101 | 2 | 09:30 |
| P102 | 1 | 10:00 |
| P103 | 3 | 08:45 |
| P104 | 1 | 09:15 |
| P105 | 2 | 08:30 |
| P106 | 3 | 10:15 |

**Sorting Order:** Urgency ascending, then arrival time ascending.

## 3. Pseudocode

```text id="y6z1z2"
START

SET appointments = given appointment records

// Compare appointments

FUNCTION COMES_BEFORE(A, B)

    IF A.urgency < B.urgency
        RETURN TRUE

    ELSE IF A.urgency = B.urgency
        RETURN A.arrivalTime < B.arrivalTime

    ELSE
        RETURN FALSE
    END IF

END FUNCTION


// Selection Sort

SET selectionSwaps = 0

FOR i = 0 TO length(appointments) - 2

    SET minIndex = i

    FOR j = i + 1 TO length(appointments) - 1

        IF COMES_BEFORE(appointments[j], appointments[minIndex])
            SET minIndex = j
        END IF

    END FOR

    IF minIndex != i
        SWAP appointments[i] AND appointments[minIndex]
        INCREMENT selectionSwaps
    END IF

END FOR

PRINT "Selection Sort Result"
PRINT appointments
PRINT "Selection Sort Swaps:", selectionSwaps


// Quick Sort

SET quickSwaps = 0

FUNCTION QUICK_SORT(appointments, low, high)

    IF low < high

        SET pivotIndex = PARTITION(appointments, low, high)

        CALL QUICK_SORT(appointments, low, pivotIndex - 1)
        CALL QUICK_SORT(appointments, pivotIndex + 1, high)

    END IF

END FUNCTION


FUNCTION PARTITION(appointments, low, high)

    SET pivot = appointments[high]
    SET i = low - 1

    FOR j = low TO high - 1

        IF COMES_BEFORE(appointments[j], pivot)

            INCREMENT i
            SWAP appointments[i] AND appointments[j]
            INCREMENT quickSwaps

        END IF

    END FOR

    SWAP appointments[i + 1] AND appointments[high]
    INCREMENT quickSwaps

    RETURN i + 1

END FUNCTION

CALL QUICK_SORT(appointments, 0, length(appointments) - 1)

PRINT "Quick Sort Result"
PRINT appointments
PRINT "Quick Sort Swaps:", quickSwaps

STOP
```

## 4. Expected Output

**Selection Sort Result:**

| Patient ID | Urgency Level | Arrival Time |
|---|---:|---|
| P104 | 1 | 09:15 |
| P102 | 1 | 10:00 |
| P105 | 2 | 08:30 |
| P101 | 2 | 09:30 |
| P103 | 3 | 08:45 |
| P106 | 3 | 10:15 |

**Quick Sort Result:**

| Patient ID | Urgency Level | Arrival Time |
|---|---:|---|
| P104 | 1 | 09:15 |
| P102 | 1 | 10:00 |
| P105 | 2 | 08:30 |
| P101 | 2 | 09:30 |
| P103 | 3 | 08:45 |
| P106 | 3 | 10:15 |

**Note:** Exact swap counts depend on the implementation's swap-counting convention and pivot strategy. Execution time must be measured at runtime.

## 5. Complexity Analysis

| Algorithm | Best Case | Average Case | Worst Case | Extra Space |
|---|---|---|---|---|
| Selection Sort | O(n²) | O(n²) | O(n²) | O(1) |
| Quick Sort | O(n log n) | O(n log n) | O(n²) | O(log n) average recursion space |