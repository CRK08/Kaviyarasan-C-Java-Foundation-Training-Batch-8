# Day 2 – Set 1 – Task 4: Sliding Window

## 1. Problem Statement

Given requests-per-minute for 24 hours, find the busiest continuous 3-hour window using a sliding window.

## 2. Sample Input

```text
Requests per hour (24 hours):

[120, 150, 180, 200, 250, 300,
 350, 400, 450, 500, 480, 460,
 420, 390, 360, 330, 300, 270,
 240, 210, 180, 150, 130, 100]

Window Size = 3 hours
```

## 3. Pseudocode

```text
START

INPUT requestCounts
windowSize = 3

currentSum = 0

FOR i = 0 TO windowSize - 1:
    currentSum = currentSum + requestCounts[i]

maxSum = currentSum
bestStart = 0

FOR i = windowSize TO 23:
    currentSum = currentSum + requestCounts[i]
    currentSum = currentSum - requestCounts[i - windowSize]

    IF currentSum > maxSum:
        maxSum = currentSum
        bestStart = i - windowSize + 1

bestEnd = bestStart + windowSize - 1

PRINT "Busiest Window:"
PRINT bestStart + 1 TO bestEnd + 1

PRINT "Maximum Requests:"
PRINT maxSum

END
```

## 4. Expected Output

```text
Busiest Window:
Hour 9 to Hour 11

Maximum Requests:
1430
```

## 5. Complexity Analysis

Let `n` be the total number of hourly request counts.

| Operation | Time Complexity |
|---|---|
| Calculate first window | O(k) |
| Slide through remaining windows | O(n) |
| Overall Time | O(n) |
| Space | O(1) |

Here, `k` is the window size (3 hours).