# Day 2 – Set 1 – Task 3: Graph – Microservice Deployment Dependencies

## 1. Problem Statement

Model microservice deployment dependencies (cart → pricing → inventory, and so on) as a graph; produce a valid deployment order with BFS/DFS and detect a circular dependency.

## 2. Sample Input

```text
Microservices:
Cart, Pricing, Inventory, Payment, User, Notification

Dependencies:
Cart -> Pricing
Cart -> Inventory
Pricing -> Payment
Inventory -> Payment
Payment -> Notification
User -> Cart
```

## 3. Pseudocode

```text
START

CREATE a directed graph using an adjacency list

ADD all microservices as vertices

ADD dependencies as directed edges

CREATE an empty queue
CREATE a visited set
CREATE an empty deployment order list

BFS(start):
    MARK start as visited
    ADD start to queue

    WHILE queue is NOT empty:
        current = REMOVE from queue
        PRINT current

        FOR each neighbour of current:
            IF neighbour is NOT visited:
                MARK neighbour as visited
                ADD neighbour to queue


DFS(node):
    MARK node as visited
    PRINT node

    FOR each neighbour of node:
        IF neighbour is NOT visited:
            DFS(neighbour)


DETECT CYCLE USING DFS:
    CREATE visited set
    CREATE recursionStack set

    DFS_CYCLE(node):
        MARK node as visited
        ADD node to recursionStack

        FOR each neighbour of node:
            IF neighbour is NOT visited:
                IF DFS_CYCLE(neighbour) == TRUE:
                    RETURN TRUE

            ELSE IF neighbour is in recursionStack:
                RETURN TRUE

        REMOVE node from recursionStack
        RETURN FALSE

    FOR each vertex in graph:
        IF vertex is NOT visited:
            IF DFS_CYCLE(vertex) == TRUE:
                PRINT "Circular Dependency Found"
                STOP

    PRINT "No Circular Dependency"


MAIN:

    ADD the given microservices and dependencies

    PRINT "BFS Traversal:"
    BFS("User")

    CLEAR visited set

    PRINT "DFS Traversal:"
    FOR each unvisited vertex:
        DFS(vertex)

    CHECK the graph for circular dependencies

    IF no cycle exists:
        PRINT "No Circular Dependency"
    ELSE:
        PRINT "Circular Dependency Found"

END
```

## 4. Expected Output

```text
BFS Traversal:
User, Cart, Pricing, Inventory, Payment, Notification

DFS Traversal:
User, Cart, Pricing, Payment, Notification, Inventory

Circular Dependency:
No Circular Dependency

Deployment Order:
User, Cart, Pricing, Inventory, Payment, Notification
```

## 5. Complexity Analysis

Let V be the number of vertices (microservices) and E be the number of edges (dependencies).

| Operation | Time Complexity |
|---|---|
| BFS | O(V + E) |
| DFS | O(V + E) |
| Cycle Detection | O(V + E) |
| Space Complexity | O(V + E) |