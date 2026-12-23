# Day 2 – Set 3 – Task 1: Binary Search Tree

## 1. Problem Statement

Store hub codes in a BST and implement search and insert; identify the height of the tree for a given insertion order and explain the effect of sorted input.

## 2. Sample Input

```text
Hub Codes:
50, 30, 70, 20, 40, 60, 80

Search Hub Code:
40

Additional Input (Sorted Order):
10, 20, 30, 40, 50, 60, 70
```

## 3. Pseudocode

```text
START

CREATE an empty BST root = NULL

INSERT(root, code):
    IF root is NULL:
        CREATE new node with code
        RETURN new node

    IF code < root.data:
        root.left = INSERT(root.left, code)

    ELSE IF code > root.data:
        root.right = INSERT(root.right, code)

    RETURN root


SEARCH(root, target):
    IF root is NULL:
        RETURN NOT FOUND

    IF root.data == target:
        RETURN FOUND

    IF target < root.data:
        RETURN SEARCH(root.left, target)

    ELSE:
        RETURN SEARCH(root.right, target)


FIND_HEIGHT(root):
    IF root is NULL:
        RETURN -1

    leftHeight = FIND_HEIGHT(root.left)
    rightHeight = FIND_HEIGHT(root.right)

    RETURN 1 + MAX(leftHeight, rightHeight)


MAIN:

    hubCodes = [50, 30, 70, 20, 40, 60, 80]

    FOR each code in hubCodes:
        root = INSERT(root, code)

    PRINT "Search Hub Code 40:"
    PRINT SEARCH(root, 40)

    height = FIND_HEIGHT(root)
    PRINT "Tree Height:", height

    CREATE another empty BST sortedRoot = NULL

    sortedCodes = [10, 20, 30, 40, 50, 60, 70]

    FOR each code in sortedCodes:
        sortedRoot = INSERT(sortedRoot, code)

    sortedHeight = FIND_HEIGHT(sortedRoot)

    PRINT "Height for Sorted Input:", sortedHeight

END
```

## 4. Expected Output

```text
Search Hub Code 40:
FOUND

Tree Height (Edges):
2

Height for Sorted Input (Edges):
6
```

## 5. Complexity Analysis

Let `n` be the number of hub codes and `h` be the height of the BST.

| Operation | Average Case | Worst Case |
|---|---|---|
| Insertion | O(log n) | O(n) |
| Searching | O(log n) | O(n) |
| Finding Height | O(n) | O(n) |
| Space | O(n) | O(n) |