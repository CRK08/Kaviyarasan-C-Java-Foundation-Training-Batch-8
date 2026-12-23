# Day 2 – Set 2 – Task 3: Graph – Insurance Approval Workflow

## 1. Problem Statement

Model claim approval stages (registration, assessment, surveyor, settlement) as a directed graph and find the shortest path between two stages using BFS; detect loops using DFS.

## 2. Sample Input

```text id="n3s2pd"
Approval Stages:
Registration, Assessment, Surveyor, Verification, Settlement

Dependencies:
Registration -> Assessment
Assessment -> Surveyor
Assessment -> Verification
Surveyor -> Settlement
Verification -> Settlement

Start Stage: Registration
Destination Stage: Settlement
```

## 3. Pseudocode

```text id="b8r6tc"
START

CREATE a directed graph using an adjacency list

ADD all approval stages as vertices
ADD all dependencies as directed edges

BFS(start, destination):

    CREATE an empty queue
    CREATE a visited set
    CREATE a parent map

    MARK start as visited
    ADD start to queue

    WHILE queue is NOT empty:

        current = REMOVE from queue

        IF current == destination:
            BREAK

        FOR each neighbour of current:

            IF neighbour is NOT visited:
                MARK neighbour as visited
                parent[neighbour] = current
                ADD neighbour to queue

    IF destination is NOT visited:
        PRINT "No Path Found"
    ELSE:
        TRACE parent map from destination to start
        REVERSE the path
        PRINT shortest path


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


DETECT_CYCLE:

    CREATE an empty visited set
    CREATE an empty recursionStack

    FOR each vertex in graph:

        IF vertex is NOT visited:
            IF DFS_CYCLE(vertex) == TRUE:
                PRINT "Circular Dependency Found"
                RETURN

    PRINT "No Circular Dependency"


MAIN:

    ADD the approval stages and dependencies

    PRINT "Shortest Approval Path:"
    BFS("Registration", "Settlement")

    PRINT "Cycle Detection:"
    DETECT_CYCLE()

END
```

## 4. Expected Output

```text id="k5f9wx"
Shortest Approval Path:
Registration -> Assessment -> Surveyor -> Settlement

Cycle Detection:
No Circular Dependency
```

Another shortest path is:

```text id="6x2j8f"
Registration -> Assessment -> Verification -> Settlement
```

Both paths contain 3 edges.

## 5. Complexity Analysis

Let V be the number of approval stages and E be the number of dependencies.

| Operation | Time Complexity |
|---|---|
| BFS | O(V + E) |
| DFS | O(V + E) |
| Cycle Detection | O(V + E) |
| Space Complexity | O(V + E) |