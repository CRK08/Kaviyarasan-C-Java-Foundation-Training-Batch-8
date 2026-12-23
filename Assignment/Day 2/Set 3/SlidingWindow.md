# Day 2 – Set 3 – Task 4: Sliding Window – Highest Average Parcel Count

## 1. Problem Statement

Given hourly parcel counts, find the 4-hour window with the highest average using a sliding window.

## 2. Sample Input

**Hourly Parcel Counts (24 hours):**

```text
[12, 15, 18, 20, 25, 30, 35, 40,
 45, 50, 55, 60, 58, 54, 50, 48,
 45, 42, 38, 34, 30, 26, 20, 16]
```

Window Size: 4 hours

## 3. Pseudocode

```text
START

SET parcelCounts = given hourly parcel counts
SET windowSize = 4
SET totalHours = length of parcelCounts

// Calculate the sum of the first 4 hours

SET windowSum = 0

FOR i = 0 TO windowSize - 1
    windowSum = windowSum + parcelCounts[i]
END FOR

SET maxSum = windowSum
SET bestStart = 0

// Slide the window one hour at a time

FOR i = windowSize TO totalHours - 1

    windowSum = windowSum + parcelCounts[i]
    windowSum = windowSum - parcelCounts[i - windowSize]

    IF windowSum > maxSum
        maxSum = windowSum
        bestStart = i - windowSize + 1
    END IF

END FOR

SET highestAverage = maxSum / windowSize
SET bestEnd = bestStart + windowSize - 1

PRINT "Best 4-hour window:"
PRINT bestStart + 1 TO bestEnd + 1
PRINT "Maximum parcel count:", maxSum
PRINT "Highest average:", highestAverage

STOP
```

## 4. Expected Output

```text
Best 4-hour window: Hours 11 to 14
Maximum parcel count: 227
Highest average: 56.75 parcels per hour
```

Calculation:

(55 + 60 + 58 + 54) / 4 = 56.75

## 5. Complexity Analysis

| Operation | Time Complexity | Space Complexity |
|---|---|---|
| Calculate first window | O(k) | O(1) |
| Slide through remaining hours | O(n) | O(1) |
| Overall algorithm | O(n) | O(1) |

Where:
- n = Total number of hourly records
- k = Window size (4 hours)