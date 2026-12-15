# M2 - Josephus Problem (Recursion)

## Problem
Find the survivor in a circle of n people when every k-th person is eliminated.

Example:
- n = 7
- k = 3
- Survivor = 4

## 1. Brute Force Approach
- Uses a boolean array to track eliminated people.
- Simulates the elimination process one person at a time.
- Time Complexity: O(n * k)
- Space Complexity: O(n)

## 2. Efficient Recursive Approach
Uses the Josephus recurrence:

J(1, k) = 0

J(n, k) = (J(n - 1, k) + k) % n

The result is converted from zero-based to one-based indexing.

- Time Complexity: O(n)
- Space Complexity: O(n) due to recursion.

## 3. Test Cases

| n | k | Expected Survivor | Result |
|---|---|---|---|
| 7 | 3 | 4 | PASS |
| 5 | 2 | 3 | PASS |
| 1 | 3 | 1 | PASS |
| 4 | 2 | 1 | PASS |
| 10 | 1 | 10 | PASS |

## 4. Performance Comparison

| Input Size | Brute Force Steps | Recursive Calls |
|---:|---:|---:|
| 100 | 1058 | 100 |
| 500 | 7268 | 500 |
| 1000 | 16226 | 1000 |
| 2000 | 35838 | 2000 |

## 5. Conclusion
The recursive approach solves the Josephus problem in O(n) time.
All five test cases passed successfully.

