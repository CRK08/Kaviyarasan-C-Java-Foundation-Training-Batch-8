# Day 2 – Set 3 – Task 2: HashMap – Parcel Tracking

## 1. Problem Statement

Build a lookup of parcel tracking numbers using a hash map; implement a check that reports parcels scanned twice at the same hub.

## 2. Sample Input

```text
Parcel Scanning Records:

Tracking Number    Hub Code
TR101              HUB01
TR102              HUB02
TR103              HUB01
TR101              HUB01
TR104              HUB03
TR102              HUB04
TR105              HUB02
TR103              HUB01
```

## 3. Pseudocode

```text
START

CREATE an empty HashMap called parcelMap

FOR each scanningRecord:

    trackingNumber = scanningRecord.trackingNumber
    hubCode = scanningRecord.hubCode

    IF parcelMap CONTAINS trackingNumber:

        previousHubs = parcelMap[trackingNumber]

        IF previousHubs CONTAINS hubCode:
            PRINT "Duplicate Scan Found:",
                  trackingNumber, hubCode

        ELSE:
            ADD hubCode to previousHubs

    ELSE:
        CREATE an empty set called hubSet
        ADD hubCode to hubSet
        parcelMap[trackingNumber] = hubSet

END FOR

PRINT "Parcel Tracking Details:"

FOR each trackingNumber in parcelMap:
    PRINT trackingNumber, parcelMap[trackingNumber]

END
```

## 4. Expected Output

```text
Duplicate Scan Found: TR101 HUB01
Duplicate Scan Found: TR103 HUB01

Parcel Tracking Details:

TR101 -> HUB01
TR102 -> HUB02, HUB04
TR103 -> HUB01
TR104 -> HUB03
TR105 -> HUB02
```

## 5. Complexity Analysis

Let `n` be the number of scanning records.

| Operation | Average Case | Worst Case |
|---|---|---|
| HashMap Insertion | O(1) | O(n) |
| HashMap Searching | O(1) | O(n) |
| Duplicate Detection | O(n) | O(n²) |
| Space | O(n) | O(n) |