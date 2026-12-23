Day 1 – Problem Solving Techniques and Data Structures – I

Topics covered: Algorithm Basics · Data Structures Basics · Sorting Techniques · Searching Techniques · Hands-on Problem Solving Lab I

Set 1 – Retail Order Desk

Business Scenario:

An online retailer processes about 50,000 orders a day. Support agents must locate an order instantly, the warehouse needs orders ranked for dispatch, and finance must flag duplicate submissions before payment is captured.

Tasks:

1.	Load orders.csv (orderId, customerId, amount, createdAt). Implement linear search and binary search to retrieve an order by ID, benchmark both on 50,000 records and explain the observed difference.
2.	Implement one O(n²) and one O(n log n) sorting algorithm in Java to rank orders by amount (descending). Trace the first three passes on paper and compare both against the built-in sort on 10,000 records.
3.	Detect duplicate orders (same customerId and amount within the same minute) using a hash-based structure. State the time and space complexity.
4.	Build your own Stack to support 'undo last order edit' and your own Queue to model the dispatch line; then replace them with the built-in equivalents and compare.
5.	Compute the minimum number of notes/coins for a refund amount using a greedy approach. Show one denomination set where greedy fails and solve it with dynamic programming.

Deliverables:

Source code, console output for each task and a one-page note giving the complexity and the data-structure rationale for every task.

Set 2 – Retail Banking Transaction Review

Business Scenario:

A retail bank's operations team reviews the day's card transactions. Auditors need quick look-ups by transaction ID, ordered statements for customers, and an early warning when the same transaction is posted twice.

Tasks:

1.	Search a sorted list of 100,000 transaction IDs using binary search; count the number of comparisons for the best, average and worst cases and compare with linear search.
2.	Sort a customer's statement by posting date using insertion sort and merge sort. Explain stability and show why it matters when two transactions share the same timestamp.
3.	Identify duplicate postings (same account, amount and merchant within 60 seconds) and justify the data structure used.
4.	Use a queue to model the manual-review backlog (first in, first out) and a stack to model 'reverse last adjustment'; implement both without library collections first.
5.	Apply divide-and-conquer to find the highest and lowest transaction amount in a day's file, then compare with a brute-force scan.

Deliverables:

Working code, sample input/output and a complexity table (best/average/worst case, space) with a short justification for each choice.

Set 3 – Hospital Appointment Desk

Business Scenario:

A multi-speciality hospital runs its appointment desk on a shared roster. Receptionists search for patients, doctors need the day's list sorted by urgency, and the system must prevent the same patient from being booked twice in one slot.

Tasks:

1.	Implement linear and binary search over 20,000 patient records keyed by patient ID; measure the time for 1,000 look-ups and explain the result.
2.	Sort the day's appointments by urgency level and then by arrival time using selection sort and quick sort; compare the number of swaps and the running time.
3.	Detect double-booked slots (same patient and slot) with the most suitable data structure and explain why a list scan is not acceptable at this volume.
4.	Model the walk-in token line with a Queue and the 'recent patients viewed' history with a Stack, each implemented from scratch.
5.	Use dynamic programming to find the maximum number of appointments a doctor can attend in a shift given a set of overlapping time slots with different durations (greedy comparison expected).

Deliverables:

Code with test data, a trace of one sorting algorithm on paper (scanned or typed) and a short note on complexity and data-structure choice.