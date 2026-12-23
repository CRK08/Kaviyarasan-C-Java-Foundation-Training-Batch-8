# Day 2 – Set 2 – Task 4: Sliding Window

## 1. Problem Statement

Find the longest run of consecutive days on which claims exceeded 100 using a sliding window.

## 2. Sample Input

```text
Daily Claim Counts:

[80, 120, 135, 150, 90, 110, 125, 140,
 160, 170, 95, 105, 115, 130, 85]

Threshold = 100 claims
```

## 3. Pseudocode

```text
START

INPUT claimCounts
threshold = 100

longestRun = 0
currentRun = 0
bestStart = -1
currentStart = -1

FOR i = 0 TO length(claimCounts) - 1:

    IF claimCounts[i] > threshold:

        IF currentRun == 0:
            currentStart = i

        currentRun = currentRun + 1

        IF currentRun > longestRun:
            longestRun = currentRun
            bestStart = currentStart

    ELSE:
        currentRun = 0

bestEnd = bestStart + longestRun - 1

IF longestRun == 0:
    PRINT "No days exceeded the threshold"
ELSE:
    PRINT "Longest Consecutive Run:", longestRun
    PRINT "Starting Day:", bestStart + 1
    PRINT "Ending Day:", bestEnd + 1

END
```

## 4. Expected Output

```text
Threshold: 100 claims

Longest Consecutive Run: 4 days
Starting Day: 6
Ending Day: 9
```

## 5. Complexity Analysis

Let `n` be the number of days.

| Operation | Time Complexity |
|---|---|
| Checking daily claims | O(n) |
| Finding longest consecutive run | O(n) |
| Overall Time | O(n) |
| Space | O(1) |