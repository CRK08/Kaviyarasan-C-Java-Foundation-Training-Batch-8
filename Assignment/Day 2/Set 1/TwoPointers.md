# Day 2 – Set 1 – Task 5: Two Pointers

## 1. Problem Statement

Given a sorted list of order values, use two pointers to find all pairs that add up to a gift-card value.

## 2. Sample Input

```text
Order Values:
[10, 20, 30, 40, 50, 60, 70, 80]

Gift Card Value:
90
```

## 3. Pseudocode

```text
START

INPUT orderValues
INPUT giftCardValue

left = 0
right = length(orderValues) - 1

WHILE left < right:

    currentSum = orderValues[left] + orderValues[right]

    IF currentSum == giftCardValue:
        PRINT orderValues[left], orderValues[right]

        left = left + 1
        right = right - 1

    ELSE IF currentSum < giftCardValue:
        left = left + 1

    ELSE:
        right = right - 1

END WHILE

END
```

## 4. Expected Output

```text
Gift Card Value: 90

Matching Pairs:
10 + 80 = 90
20 + 70 = 90
30 + 60 = 90
40 + 50 = 90
```

## 5. Complexity Analysis

Let `n` be the number of order values.

| Operation | Complexity |
|---|---|
| Time | O(n) |
| Space | O(1) |