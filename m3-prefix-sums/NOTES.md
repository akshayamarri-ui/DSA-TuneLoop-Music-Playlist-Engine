# M3 - Prefix Sums

## 1. Problem Statement
Find the total duration of songs between two given array positions.

Example:
Durations = [210, 185, 240, 200, 260, 195]

Query [1, 3] = 625
Query [0, 5] = 1290

## 2. Brute Force Approach
- Use a loop from left to right.
- Add each song duration to the sum.
- Return the total.

Time Complexity: O(n) per query
Space Complexity: O(1)

## 3. Efficient Prefix Sum Approach
- Create a prefix sum array.
- Store cumulative sums.
- Use subtraction to calculate the requested range.

Formula:
RangeSum(L, R) = P[R] - P[L - 1], when L > 0.

If L = 0:
RangeSum(L, R) = P[R].

Time Complexity:
Preprocessing: O(n)
Each query: O(1)

Space Complexity: O(n)

## 4. Test Cases

| Query | Expected | Actual | Result |
|---|---:|---:|---|
| [1, 3] | 625 | 625 | PASS |
| [0, 5] | 1290 | 1290 | PASS |
| [2, 2] | 240 | 240 | PASS |
| [0, 0] | 10 | 10 | PASS |
| [1, 2] | 50 | 50 | PASS |

## 5. Performance Comparison

One range query was measured for each input size.
Prefix sum operations include preprocessing.

| Input Size | Brute Force Ops | Prefix Sum Ops |
|---:|---:|---:|
| 100 | 50 | 101 |
| 500 | 250 | 501 |
| 1000 | 500 | 1001 |
| 2000 | 1000 | 2001 |

## 6. Conclusion
Brute force calculates each range by visiting its elements.
Prefix sums require preprocessing but answer each query in O(1).
Prefix sums are more efficient when multiple range queries are performed.
All five test cases passed successfully.
