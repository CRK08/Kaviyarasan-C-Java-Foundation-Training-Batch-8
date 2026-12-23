# Task 3: Graph – BFS and DFS for Hub Connectivity

## 1. Problem Statement

Represent 10 hubs and their direct routes as an adjacency list; find the route with the fewest hops between two hubs (BFS) and list every hub reachable from the central depot (DFS).

**Assumption:** All routes are bidirectional.

## 2. Sample Input

**Hubs:**

H1 (Central Depot), H2, H3, H4, H5, H6, H7, H8, H9, H10.

**Direct Routes:**

- H1 – H2
- H1 – H3
- H2 – H4
- H2 – H5
- H3 – H6
- H4 – H7
- H5 – H7
- H5 – H8
- H6 – H8
- H7 – H9
- H8 – H10

**BFS Source:** H1  
**BFS Destination:** H9  
**DFS Starting Hub:** H1

## 3. Pseudocode

```text
START

CREATE an adjacency list for 10 hubs

FOR each direct route (A, B)
    ADD B to A's adjacency list
    ADD A to B's adjacency list
END FOR

// BFS - Find the route with the fewest hops

CREATE an empty queue
CREATE an empty visited set
CREATE a parent map

ADD source H1 to queue
MARK H1 as visited
SET parent[H1] = NULL

WHILE queue is not empty
    REMOVE the front hub and store it as current

    IF current = H9
        BREAK
    END IF

    FOR each neighbor of current
        IF neighbor is not visited
            MARK neighbor as visited
            SET parent[neighbor] = current
            ADD neighbor to queue
        END IF
    END FOR
END WHILE

IF H9 is visited
    CREATE an empty path
    SET current = H9

    WHILE current is not NULL
        ADD current to the beginning of path
        SET current = parent[current]
    END WHILE

    PRINT shortest path
ELSE
    PRINT "No route found"
END IF

// DFS - Find all reachable hubs

CREATE an empty visited set

FUNCTION DFS(hub)
    MARK hub as visited
    PRINT hub

    FOR each neighbor of hub
        IF neighbor is not visited
            CALL DFS(neighbor)
        END IF
    END FOR
END FUNCTION

PRINT "Hubs reachable from Central Depot:"
CALL DFS(H1)

STOP
```

## 4. Expected Output

**BFS – Shortest Route:**

H1 → H2 → H4 → H7 → H9

Total hops: 4

**DFS – Reachable Hubs:**

H1, H2, H4, H7, H5, H8, H6, H3, H10, H9

Total reachable hubs: 10

## 5. Complexity Analysis

| Operation | Time Complexity | Space Complexity |
|---|---|---|
| Build adjacency list | O(V + E) | O(V + E) |
| BFS | O(V + E) | O(V) |
| DFS | O(V + E) | O(V) |

Where:
- V = Number of hubs (vertices)
- E = Number of direct routes (edges)