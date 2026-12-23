Set 1 – Retail Order Desk

ASSIGNMENT – COMPLEXITY, EXECUTION RESULTS & DATA STRUCTURE RATIONALE

Business Scenario:
An online retailer processes about 50,000 orders a day. Support agents must locate an order instantly, the warehouse needs orders ranked for dispatch, and finance must flag duplicate submissions before payment is captured.

TASK 1 – SEARCHING (LINEAR SEARCH & BINARY SEARCH)

Data Structure: Array

Execution Results:
- Linear Search: Target record found (as per program output).
- Binary Search: Target record found (as per program output).
- Linear Search Performance: 2567300 ns
- Binary Search Performance: 66900 ns

Time Complexity:
- Linear Search: O(n)
- Binary Search: O(log n)

Space Complexity:
- Both: O(1) for iterative implementations.

Rationale:
Linear Search checks records sequentially and works with unsorted data. Binary Search repeatedly divides the search range into halves and requires sorted data.

TASK 2 – SORTING (BUBBLE SORT, MERGE SORT & BUILT-IN SORT)

Data Structure: Array

Execution Results:
- Bubble Sort: Records sorted in descending order of amount.
- Merge Sort: Records sorted in descending order of amount.
- Built-in Sort: Records sorted in descending order of amount.

Performance Results:
- Bubble Sort: 160,610,500 ns
- Merge Sort: 6,111,500 ns
- Built-in Sort: 10,282,300 ns

Time Complexity:
- Bubble Sort: O(n²)
- Merge Sort: O(n log n)
- Built-in Sort: O(n log n) for object arrays.

Space Complexity:
- Bubble Sort: O(1)
- Merge Sort: O(n)
- Built-in Sort: Depends on implementation.

Rationale:
Bubble Sort is simple but inefficient for large datasets. Merge Sort provides efficient sorting, while built-in sorting uses Java's optimized implementation.

TASK 3 – DUPLICATE DETECTION

Data Structure: HashSet

Execution Results:
- Duplicate records: Detected using customer ID and amount within the same minute.
- Duplicate detection completed using HashSet.

Time Complexity:
- Average: O(n)
- Worst: O(n²) under severe hash collisions.

Space Complexity:
- O(n)

Rationale:
HashSet stores unique elements and provides efficient average-case insertion and lookup. It helps identify duplicate records without repeatedly comparing every pair.

TASK 4 – STACK AND QUEUE

Data Structures: ArrayList and ArrayDeque

PART A – STACK (UNDO OPERATIONS)

Execution Results:
- Three orders edited.
- Order 1003 undone first.
- Order 1002 undone second.
- Previous amounts successfully restored.

Performance:
- Manual Stack: 16931900 ns
- Built-in Stack (ArrayDeque): 497700 ns

Time Complexity:
- Push: O(1) amortized
- Pop: O(1)
- Peek: O(1)

Space Complexity:
- O(n)

Rationale:
Stack follows LIFO (Last In, First Out). It is suitable for undo operations because the most recent edit must be reversed first.

PART B – QUEUE (ORDER DISPATCH)

Execution Results:
- Five orders inserted into the queue.
- Orders dispatched in arrival order: 1001, 1002, 1003, 1004, 1005.

Performance:
- Manual Queue: 6943800 ns
- Built-in Queue (ArrayDeque): 570700 ns

Time Complexity:
- Enqueue: O(1) amortized
- Manual Dequeue using ArrayList.remove(0): O(n)
- Built-in Dequeue using ArrayDeque: O(1)

Space Complexity:
- O(n)

Rationale:
Queue follows FIFO (First In, First Out). It is suitable for order dispatch because orders are processed in the order they arrive.

TASK 5 – MINIMUM COIN CHANGE (DYNAMIC PROGRAMMING & GREEDY)

Data Structure: Array (DP Table)

Execution Results:

Dynamic Programming:
- Minimum Coins: 2
- Performance: 5,935,300 ns

Greedy:
- 50 × 1
- 20 × 2
- 2 × 1
- 1 × 1
- Total Notes/Coins: 5
- Performance: 9,731,700 ns

Time Complexity:
- Dynamic Programming: O(A × C)
- Greedy: O(C + K), assuming direct counting of selected coins.

Space Complexity:
- Dynamic Programming: O(A)
- Greedy: O(C)

Rationale:
<<<<<<< HEAD:Assignment/Day 1/Set 1/Assignment report.md
Dynamic Programming evaluates possible combinations and guarantees the minimum coin count for the standard unlimited coin-change problem. Greedy selects the largest available denomination first but does not always guarantee an optimal solution.
=======
Dynamic Programming evaluates possible combinations and guarantees the minimum coin count for the standard unlimited coin-change problem. Greedy selects the largest available denomination first but does not always guarantee an optimal solution.

OVERALL CONCLUSION

Different data structures and algorithms are selected according to the problem requirements. Searching locates records, sorting arranges records, HashSet detects duplicates, Stack handles undo operations, Queue manages dispatch order, and Dynamic Programming solves optimization problems.

The selection of an appropriate algorithm improves efficiency in terms of execution time and memory usage.
>>>>>>> b8a137ef7c2aacd63a1f20bae04a9ae871768b51:Assignment/Day 1/Assignment report.txt
