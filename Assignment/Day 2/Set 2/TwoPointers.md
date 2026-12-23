# Day 2 – Set 2 – Task 5: Two Pointers

## 1. Problem Statement

Using two pointers, merge two sorted claim lists (from two regional offices) into a single sorted list without extra sorting.

## 2. Sample Input

```text
Regional Office 1:
[101, 105, 109, 115, 120]

Regional Office 2:
[102, 104, 110, 112, 125]
```

## 3. Pseudocode

```text
START

INPUT list1
INPUT list2

i = 0
j = 0

CREATE an empty mergedList

WHILE i < length(list1) AND j < length(list2):

    IF list1[i] <= list2[j]:
        ADD list1[i] to mergedList
        i = i + 1

    ELSE:
        ADD list2[j] to mergedList
        j = j + 1

WHILE i < length(list1):
    ADD list1[i] to mergedList
    i = i + 1

WHILE j < length(list2):
    ADD list2[j] to mergedList
    j = j + 1

PRINT "Merged Sorted Claim List:"
PRINT mergedList

END
```

## 4. Expected Output

```text
Regional Office 1:
101, 105, 109, 115, 120

Regional Office 2:
102, 104, 110, 112, 125

Merged Sorted Claim List:
101, 102, 104, 105, 109, 110, 112, 115, 120, 125
```

## 5. Complexity Analysis

Let `n` be the number of elements in the first list and `m` be the number of elements in the second list.

| Operation | Complexity |
|---|---|
| Merging two sorted lists | O(n + m) |
| Space | O(n + m) |