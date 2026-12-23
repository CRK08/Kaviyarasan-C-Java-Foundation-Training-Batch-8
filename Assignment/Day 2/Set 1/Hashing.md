# Day 2 – Set 1 – Task 2: Hash Table and HashMap

## Problem Statement

Implement a small hash table with chaining for SKU look-up, demonstrate one collision, then solve the same problem with the built-in hash map and compare the look-up time for 100,000 SKUs.

## Sample Input

```text
SKU IDs:
101, 102, 103, 104, 105, 106, 107, 108, 109, 110

Search SKU:
105

Hash Table Size:
5

Hash Function:
h(key) = key MOD 5
```

## Pseudocode

```text
START

CREATE a hash table with 5 empty buckets

DEFINE HASH(key):
    RETURN key MOD 5

INSERT(key, value):
    index = HASH(key)
    ADD key and value to the linked list at hashTable[index]

SEARCH(key):
    index = HASH(key)

    FOR each entry in hashTable[index]:
        IF entry.key == key:
            RETURN entry.value

    RETURN NOT FOUND


MAIN:

    skuList = [101, 102, 103, 104, 105,
               106, 107, 108, 109, 110]

    FOR each sku in skuList:
        INSERT(sku, "Product-" + sku)

    PRINT "Hash Table:"
    DISPLAY all buckets

    PRINT "Search SKU 105:"
    PRINT SEARCH(105)

    PRINT "Demonstrating Collision:"
    DISPLAY entries sharing the same bucket

    CREATE an empty HashMap

    FOR each sku in skuList:
        ADD sku and product details to HashMap

   RECORD start time

        REPEAT lookup operation for 100000 SKUs:
            result = HashMap.GET(required SKU)

    RECORD end time

    IF result is NOT NULL:
        PRINT "SKU Found:", result
    ELSE:
        PRINT "SKU Not Found"

    CALCULATE lookup time

    PRINT lookup result and execution time

END
```

## Expected Output

```text
Hash Table Size: 5

Bucket 0: 105 -> 110
Bucket 1: 101 -> 106
Bucket 2: 102 -> 107
Bucket 3: 103 -> 108
Bucket 4: 104 -> 109

Search SKU 105:
Product-105

Collision Demonstration:
101 and 106 have the same bucket (1).
105 and 110 have the same bucket (0).

HashMap Search SKU 105:
Product-105

HashMap Lookup Time:
Measured execution time for 100000 lookups.
```

## Complexity Analysis

Let `n` be the number of SKUs and `m` be the hash table size.

| Operation | Average Case | Worst Case |
|---|---|---|
| Insertion (Chaining) | O(1) | O(n) |
| Searching (Chaining) | O(1) | O(n) |
| HashMap Insertion | O(1) | O(n) |
| HashMap Searching | O(1) | O(n) |

**Space Complexity:** O(n + m) for the chained hash table and O(n) for HashMap.