# Day 2 – Set 1 – Task 1: Binary Search Tree

## Problem Statement

Build a Binary Search Tree of product categories (insert, search) and print the inorder, preorder and postorder traversals for 15 sample categories.

## Sample Input

```text
Electronics, Clothing, Grocery, Books, Furniture,
Mobiles, Laptops, Men, Women, Fruits,
Vegetables, Fiction, Non-Fiction, Chairs, Tables
```

## Pseudocode

```text
START

CREATE an empty BST root = NULL

INSERT(root, category):
    IF root is NULL:
        CREATE new node with category
        RETURN new node

    IF category < root.data:
        root.left = INSERT(root.left, category)

    ELSE IF category > root.data:
        root.right = INSERT(root.right, category)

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
    categories = [
        "Electronics", "Clothing", "Grocery", "Books",
        "Furniture", "Mobiles", "Laptops", "Men",
        "Women", "Fruits", "Vegetables", "Fiction",
        "Non-Fiction", "Chairs", "Tables"
    ]

    FOR each category in categories:
        root = INSERT(root, category)

    PRINT "Inorder Traversal:"
    INORDER(root)

    PRINT "Preorder Traversal:"
    PREORDER(root)

    PRINT "Postorder Traversal:"
    POSTORDER(root)

    PRINT SEARCH(root, "Mobiles")
    PRINT SEARCH(root, "Shoes")

END
```

## Expected Output

```text
Inorder Traversal:
Books, Chairs, Clothing, Electronics, Fiction,
Fruits, Furniture, Grocery, Laptops, Men,
Mobiles, Non-Fiction, Tables, Vegetables, Women

Preorder Traversal:
Electronics, Clothing, Books, Grocery, Fruits,
Furniture, Laptops, Men, Mobiles, Women,
Non-Fiction, Fiction, Vegetables, Tables, Chairs

Postorder Traversal:
Books, Chairs, Fiction, Fruits, Tables,
Vegetables, Non-Fiction, Women, Mobiles,
Men, Laptops, Furniture, Grocery, Clothing,
Electronics

Search "Mobiles": FOUND
Search "Shoes": NOT FOUND
```

## Complexity Analysis

Let `n` be the number of product categories.

| Operation | Average Case | Worst Case |
|---|---|---|
| Insertion | O(log n) | O(n) |
| Searching | O(log n) | O(n) |
| Traversal | O(n) | O(n) |
| Space | O(n) | O(n) |

**Explanation:** A BST may become unbalanced depending on insertion order. Therefore, insertion and searching can take O(n) time in the worst case. Traversing all nodes takes O(n) time.