# B-Tree Data Structure

A **B-tree** is a self-balancing search tree that stores sorted keys and child pointers in multi-key nodes, keeping tree height low so disk or memory reads stay fast. It is widely used in database indexes and file systems.

---

## Visual Structure (Order $m = 3$, Max 2 Keys per Node)

Keys inside every node are kept in ascending order. An internal node with $k$ keys has $k + 1$ child pointers.

```text
                [ 20 | 50 ]
               /     |     \
              /      |      \
       [ 5 | 12 ]  [ 30 | 40 ]  [ 60 | 70 ]
```

* **Left subtree of `20`:** keys $< 20$ (`5`, `12`)
* **Middle subtree between `20` and `50`:** keys $> 20$ and $< 50$ (`30`, `40`)
* **Right subtree of `50`:** keys $> 50$ (`60`, `70`)

---

## Core Properties of a B-Tree (Order $m$)

1. **Uniform leaf depth:** All leaf nodes appear at the exact same level.
2. **Maximum keys per node:** Every node holds at most $m - 1$ keys.
3. **Minimum keys per node:** Every non-root node holds at least $\lceil m/2 \rceil - 1$ keys.
4. **Root minimum:** The root holds at least $1$ key (if non-empty) and has at least $2$ children if it is not a leaf.
5. **Child pointer rule:** Any internal node with $k$ keys has $k + 1$ children.

---

## Node Overflow & Split Example ($m = 3$)

Suppose a leaf node already holds `[ 10 | 20 ]` (the maximum of $2$ keys) and we insert `30`:

```text
1. Temporary overflow in leaf:
   [ 10 | 20 | 30 ]

2. Promote median key (20) to parent and split remaining keys into two nodes:
          [ 20 ]
         /      \
     [ 10 ]    [ 30 ]
```

* If the parent also overflows, the split propagates upward.
* If the root splits, a new root is created and the tree height increases by $1$.

---

## Time and Space Complexity

| Operation | Average Case | Worst Case | Notes |
| :--- | :--- | :--- | :--- |
| **Search** | $O(\log_m n)$ | $O(\log_m n)$ | High branching factor minimizes disk/page reads |
| **Insert** | $O(\log_m n)$ | $O(\log_m n)$ | Splits full nodes upward toward the root |
| **Delete** | $O(\log_m n)$ | $O(\log_m n)$ | Rebalances via sibling rotation (borrow) or merge |
| **Space** | $O(n)$ | $O(n)$ | Guaranteed at least ~50% node occupancy |

---

## Step-by-Step Operations

### 1. Search
1. Start at the root node.
2. Scan keys in ascending order to find the first key $\ge \text{target}$.
3. If equal, return the key/record.
4. If the node is a leaf, the key does not exist.
5. Otherwise, follow the child pointer immediately to the left of that key and repeat.

### 2. Insertion
1. Search down to the appropriate leaf node.
2. Insert the new key in sorted order inside the leaf.
3. If the node now contains $m$ keys (overflow), split it around the median key:
   * Left child receives the first $\lfloor (m - 1)/2 \rfloor$ keys.
   * Right child receives the remaining keys after the median.
   * Median key moves up into the parent node.
4. Repeat upward if the parent overflows.

### 3. Deletion
1. Locate the key to delete:
   * **Case A (Key is in a leaf):** Remove it directly.
   * **Case B (Key is in an internal node):** Replace it with its inorder predecessor (largest key in left subtree) or inorder successor (smallest key in right subtree), then delete that predecessor/successor from its leaf.
2. **Fix underflow** if a node has fewer than $\lceil m/2 \rceil - 1$ keys:
   * **Borrow (Rotation):** If an adjacent sibling has more than the minimum keys, move a separator key down from the parent and move a sibling key up into the parent.
   * **Merge:** If neither sibling can spare a key, merge the underfull node, a sibling, and the separating parent key into one node, then check the parent for underflow.

---

## B-Tree vs. B+ Tree

| Feature | B-Tree | B+ Tree |
| :--- | :--- | :--- |
| **Data storage** | Stored in both internal and leaf nodes | Stored **only** in leaf nodes; internal nodes store routing keys |
| **Leaf linking** | Leaves are not linked | Leaves form a doubly linked list for fast range queries |
| **Search speed** | Can terminate early at an internal node | Always traverses to a leaf node ($O(\log_m n)$) |
| **Common use cases** | File systems (e.g., HFS+, NTFS) | Relational database indexes (e.g., InnoDB, PostgreSQL) |