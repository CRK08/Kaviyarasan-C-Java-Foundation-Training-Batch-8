# Day 2 – Set 2 – Task 1: Binary Search Tree

## 1. Problem Statement

Create a BST of claim IDs with insert and search; show the three traversals and explain which traversal gives claims in sorted order.

## 2. Sample Input

```text
Claim IDs:
105, 80, 120, 60, 90, 110, 130, 50, 70, 85,
95, 108, 115, 125, 140

Search Claim ID:
90
```

## 3. Pseudocode

```text
START

CREATE an empty BST root = NULL

INSERT(root, claimID):
    IF root is NULL:
        CREATE new node with claimID
        RETURN new node

    IF claimID < root.data:
        root.left = INSERT(root.left, claimID)

    ELSE IF claimID > root.data:
        root.right = INSERT(root.right, claimID)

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


INORDER(root):
    IF root is NOT NULL:
        INORDER(root.left)
        PRINT root.data
        INORDER(root.right)


PREORDER(root):
    IF root is NOT NULL:
        PRINT root.data
        PREORDER(root.left)
        PREORDER(root.right)


POSTORDER(root):
    IF root is NOT NULL:
        POSTORDER(root.left)
        POSTORDER(root.right)
        PRINT root.data


MAIN:

    claimIDs = [105, 80, 120, 60, 90, 110, 130,
                50, 70, 85, 95, 108, 115, 125, 140]

    FOR each claimID in claimIDs:
        root = INSERT(root, claimID)

    PRINT "Inorder Traversal:"
    INORDER(root)

    PRINT "Preorder Traversal:"
    PREORDER(root)

    PRINT "Postorder Traversal:"
    POSTORDER(root)

    result = SEARCH(root, 90)

    IF result == FOUND:
        PRINT "Claim ID Found"
    ELSE:
        PRINT "Claim ID Not Found"

END
```

## 4. Expected Output

```text
Inorder Traversal:
50, 60, 70, 80, 85, 90, 95, 105,
108, 110, 115, 120, 125, 130, 140

Preorder Traversal:
105, 80, 60, 50, 70, 90, 85, 95,
120, 110, 108, 115, 130, 125, 140

Postorder Traversal:
50, 70, 60, 85, 95, 90, 80,
108, 115, 110, 125, 140, 130, 120, 105

Search Claim ID 90:
CLAIM ID FOUND
```

## 5. Complexity Analysis

Let `n` be the number of claim IDs.

| Operation | Average Case | Worst Case |
|---|---|---|
| Insertion | O(log n) | O(n) |
| Searching | O(log n) | O(n) |
| Traversal | O(n) | O(n) |
| Space | O(n) | O(n) |