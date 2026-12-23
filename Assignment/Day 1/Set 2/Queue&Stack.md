# Day 1 – Set 2 – Task 4: Queue and Stack Implementation from Scratch

## 1. Problem Statement

Use a queue to model the manual-review backlog (first in, first out) and a stack to model 'reverse last adjustment'; implement both without library collections first.

## 2. Sample Input

**Queue – Manual Review Requests:**

```text
Add: R101
Add: R102
Add: R103
Process one request
```

**Stack – Transaction Adjustments:**

```text
Push: A101
Push: A102
Push: A103
Reverse last adjustment
```

## 3. Pseudocode

```text
START

// QUEUE IMPLEMENTATION USING ARRAY

CREATE queue array with fixed capacity
SET front = 0
SET rear = -1
SET count = 0

FUNCTION ENQUEUE(request)

    IF count = capacity
        PRINT "Queue is Full"
        RETURN
    END IF

    INCREMENT rear
    SET queue[rear] = request
    INCREMENT count

END FUNCTION

FUNCTION DEQUEUE()

    IF count = 0
        PRINT "Queue is Empty"
        RETURN
    END IF

    SET request = queue[front]
    INCREMENT front
    DECREMENT count

    RETURN request

END FUNCTION

ENQUEUE(R101)
ENQUEUE(R102)
ENQUEUE(R103)

PRINT "Processed Request:", DEQUEUE()


// STACK IMPLEMENTATION USING ARRAY

CREATE stack array with fixed capacity
SET top = -1

FUNCTION PUSH(adjustment)

    IF top = capacity - 1
        PRINT "Stack is Full"
        RETURN
    END IF

    INCREMENT top
    SET stack[top] = adjustment

END FUNCTION

FUNCTION POP()

    IF top = -1
        PRINT "Stack is Empty"
        RETURN
    END IF

    SET adjustment = stack[top]
    DECREMENT top

    RETURN adjustment

END FUNCTION

PUSH(A101)
PUSH(A102)
PUSH(A103)

PRINT "Reversed Adjustment:", POP()

STOP
```

## 4. Expected Output

```text
Queue – Manual Review:

Processed Request: R101

Remaining Requests:
R102
R103


Stack – Transaction Adjustments:

Reversed Adjustment: A103

Remaining Adjustments:
A101
A102
```

## 5. Complexity Analysis

| Operation | Best Case | Average Case | Worst Case | Extra Space |
|---|---|---|---|---|
| Queue Enqueue | O(1) | O(1) | O(1) | O(1) |
| Queue Dequeue | O(1) | O(1) | O(1) | O(1) |
| Stack Push | O(1) | O(1) | O(1) | O(1) |
| Stack Pop | O(1) | O(1) | O(1) | O(1) |

The arrays use O(n) total storage for their respective capacities.