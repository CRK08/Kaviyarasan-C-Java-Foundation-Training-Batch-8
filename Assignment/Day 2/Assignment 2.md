Day 2 – Problem Solving Techniques and Data Structures – II

Set 1 – E-Commerce Catalogue and Traffic Analysis

Business Scenario:

An e-commerce platform wants faster category browsing, instant SKU look-ups and a way to size infrastructure for peak traffic.

Tasks:

1.	Build a Binary Search Tree of product categories (insert, search) and print the inorder, preorder and postorder traversals for 15 sample categories.
2.	Implement a small hash table with chaining for SKU look-up, demonstrate one collision, then solve the same problem with the built-in hash map and compare the look-up time for 100,000 SKUs.
3.	Model microservice deployment dependencies (cart → pricing → inventory, and so on) as a graph; produce a valid deployment order with BFS/DFS and detect a circular dependency.
4.	Given requests-per-minute for 24 hours, find the busiest continuous 3-hour window using a sliding window.
5.	Given a sorted list of order values, use two pointers to find all pairs that add up to a gift-card value.

Deliverables:

Source code, execution output and a decision table listing the problem, the data structure/pattern used and the reason.

Set 2 – Insurance Claims Processing

Business Scenario:

An insurer must route claims through approval stages, detect duplicate claim submissions and monitor claim spikes after a regional event.

Tasks:

1.	Create a BST of claim IDs with insert and search; show the three traversals and explain which traversal gives claims in sorted order.
2.	Use hashing to detect duplicate or near-duplicate claims (same policy number and incident date, differing only in letter case or spacing); explain how collisions are handled.
3.	Model claim approval stages (registration, assessment, surveyor, settlement) as a directed graph and find the shortest path between two stages using BFS; detect loops using DFS.
4.	Find the longest run of consecutive days on which claims exceeded 100 using a sliding window.
5.	Using two pointers, merge two sorted claim lists (from two regional offices) into a single sorted list without extra sorting.

Deliverables:

Working code, test cases covering empty input and duplicates, and a table of complexity per solution.

Set 3 – Logistics Network and Delivery Windows

Business Scenario:

A courier company is optimising hub-to-hub routing and delivery-window planning across a national network.

Tasks:

1.	Store hub codes in a BST and implement search and insert; identify the height of the tree for a given insertion order and explain the effect of sorted input.
2.	Build a lookup of parcel tracking numbers using a hash map; implement a check that reports parcels scanned twice at the same hub.
3.	Represent 10 hubs and their direct routes as an adjacency list; find the route with the fewest hops between two hubs (BFS) and list every hub reachable from the central depot (DFS).
4.	Given hourly parcel counts, find the 4-hour window with the highest average using a sliding window.
5.	Use two pointers to check whether a delivery route description is a palindrome of hub codes, ignoring case and separators.

Deliverables:

Code, graph diagram or adjacency list used, output and a short explanation of every algorithm choice.