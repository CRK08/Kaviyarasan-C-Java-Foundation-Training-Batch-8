# Day 2 – Set 2 – Task 2: Hashing

## 1. Problem Statement

Use hashing to detect duplicate or near-duplicate claims (same policy number and incident date, differing only in letter case or spacing); explain how collisions are handled.

## 2. Sample Input

```text
Claim Records:

Claim 1: Policy Number = "POL 101", Incident Date = "2026-12-10"
Claim 2: Policy Number = "pol101", Incident Date = "2026-12-10"
Claim 3: Policy Number = "POL 102", Incident Date = "2026-12-11"
Claim 4: Policy Number = "POL 103", Incident Date = "2026-12-12"
Claim 5: Policy Number = "POL103", Incident Date = "2026-12-12"
```

## 3. Pseudocode

```text
START

CREATE an empty HashSet called claimSet

FOR each claim in claimRecords:

    policy = REMOVE spaces from claim.policyNumber
    policy = CONVERT policy to uppercase

    incidentDate = claim.incidentDate

    key = policy + incidentDate

    IF claimSet CONTAINS key:
        PRINT "Duplicate Claim Found:", claim.claimID
    ELSE:
        ADD key to claimSet
        PRINT "New Claim Registered:", claim.claimID

END FOR

END
```

## 4. Expected Output

```text
New Claim Registered: Claim 1
Duplicate Claim Found: Claim 2
New Claim Registered: Claim 3
New Claim Registered: Claim 4
Duplicate Claim Found: Claim 5
```

## 5. Complexity Analysis

Let `n` be the number of claims.

| Operation | Average Case | Worst Case |
|---|---|---|
| HashSet Insertion | O(1) | O(n) |
| HashSet Searching | O(1) | O(n) |
| Duplicate Detection (all claims) | O(n) | O(n²) |
| Space | O(n) | O(n) |