# M1 - Most Played Song and Distinct Songs

## 1. Problem
Given a listening history containing song IDs, find:
- The most frequently played song.
- The number of times it was played.
- The total number of distinct songs.

## 2. Brute Force Approach
- Compare every song with all elements in the history.
- Count its occurrences.
- Check whether it was counted before.
- Update the most played song and distinct count.

Time Complexity: O(n^2)
Space Complexity: O(1)

## 3. Efficient Approach
- Use a counting array to store song frequencies.
- Traverse the history and increase the frequency.
- Traverse the counting array to find the most played song and distinct count.

Time Complexity: O(n + m)
Space Complexity: O(m)

Here:
n = Number of listening-history entries.
m = Maximum song ID + 1.

## 4. Test Cases

| Test | Input | Most Played | Count | Distinct |
|---|---|---:|---:|---:|
| Normal | [4,2,4,7,9,2,4,7] | 4 | 3 | 4 |
| Unique | [1,2,3,4] | 1 | 1 | 4 |
| Repeated | [5,5,5,5] | 5 | 4 | 1 |
| Empty | [] | -1 | 0 | 0 |

All four test cases passed.

## 5. Performance Comparison

| Input Size | Brute Force Operations | Efficient Operations |
|---:|---:|---:|
| 100 | 14950 | 200 |
| 500 | 275150 | 600 |
| 1000 | 1050400 | 1100 |
| 5000 | 25252400 | 5100 |

## 6. Conclusion
The efficient counting approach performs significantly fewer operations
than the brute-force approach for larger input sizes.

This demonstrates the benefit of using frequency counting for
the Most Played Song problem.
