# Day 1 – Set 3 – Task 4: Queue and Stack Implementation from Scratch

## 1. Problem Statement

Model the walk-in token line with a Queue and the 'recent patients viewed' history with a Stack, each implemented from scratch.

## 2. Sample Input

**Queue – Walk-in Tokens:**

```text
Add: T101
Add: T102
Add: T103
Serve one patient
```

**Stack – Recent Patients Viewed:**

```text
Push: P101
Push: P102
Push: P103
View most recent patient
```

## 3. Pseudocode

```text
START

// QUEUE IMPLEMENTATION USING ARRAY

CREATE queue array with fixed capacity
SET front = 0
SET rear = -1
SET count = 0

FUNCTION ENQUEUE(token)

    IF count = capacity
        PRINT "Queue is Full"
        RETURN
    END IF

    SET rear = (rear + 1) MOD capacity
    SET queue[rear] = token
    INCREMENT count

END FUNCTION

FUNCTION DEQUEUE()

    IF count = 0
        PRINT "Queue is Empty"
        RETURN
    END IF

    SET token = queue[front]
    SET front = (front + 1) MOD capacity
    DECREMENT count

    RETURN token

END FUNCTION

ENQUEUE(T101)
ENQUEUE(T102)
ENQUEUE(T103)

PRINT "Serving Walk-in Patient:", DEQUEUE()


// STACK IMPLEMENTATION USING ARRAY

CREATE stack array with fixed capacity
SET top = -1

FUNCTION PUSH(patientID)

    IF top = capacity - 1
        PRINT "Stack is Full"
        RETURN
    END IF

    INCREMENT top
    SET stack[top] = patientID

END FUNCTION

FUNCTION POP()

    IF top = -1
        PRINT "Stack is Empty"
        RETURN
    END IF

    SET patientID = stack[top]
    DECREMENT top

    RETURN patientID

END FUNCTION

PUSH(P101)
PUSH(P102)
PUSH(P103)

PRINT "Most Recently Viewed Patient:", POP()

STOP
```

## 4. Expected Output

```text
Queue – Walk-in Tokens:

Serving Walk-in Patient: T101

Remaining Tokens:
T102
T103


Stack – Recent Patients Viewed:

Most Recently Viewed Patient: P103

Remaining History:
P101
P102
```

## 5. Complexity Analysis

| Operation | Best Case | Average Case | Worst Case | Extra Space |
|---|---|---|---|---|
| Queue Enqueue | O(1) | O(1) | O(1) | O(1) |
| Queue Dequeue | O(1) | O(1) | O(1) | O(1) |
| Stack Push | O(1) | O(1) | O(1) | O(1) |
| Stack Pop | O(1) | O(1) | O(1) | O(1) |

Total storage for each array: O(n).