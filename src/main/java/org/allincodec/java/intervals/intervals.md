# Interval Problems — Rules of Thumb

## Core Concepts

An interval is represented as `[start, end]` (usually inclusive).

**Overlap condition** (two intervals A and B overlap if):
```
A.start <= B.end && B.start <= A.end
```

**No overlap** (A comes entirely before B):
```
A.end < B.start
```

---

## Pattern 1: Sort First

Almost every interval problem starts with sorting by start time:
```java
Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
```
- Sorting allows a single linear pass to detect overlaps/gaps.
- If start times are equal, sort by end time (ascending or descending depending on problem).

---

## Pattern 2: Merge Intervals

**When**: combine all overlapping intervals into one.

**Algorithm**:
1. Sort by start.
2. Add first interval to result.
3. For each next interval:
   - If `result.last.end >= current.start` → overlap → extend: `result.last.end = max(result.last.end, current.end)`
   - Else → no overlap → add current to result.

**Overlap check**: `last.end >= current.start`
**Merge**: `last.end = max(last.end, current.end)` (don't just assign — current may be contained inside last)

---

## Pattern 3: Insert Interval

**When**: insert a new interval into a sorted, non-overlapping list.

**Algorithm**:
1. Add all intervals that end before the new interval starts (`interval.end < new.start`).
2. Merge all intervals that overlap with the new interval (`interval.start <= new.end`).
3. Add remaining intervals as-is.

```
No overlap left:  interval.end < new.start
No overlap right: interval.start > new.end
Overlap:          everything in between → merge
```

---

## Pattern 4: Meeting Rooms / Conflict Detection

**When**: check if any two intervals overlap.

**Rule**: after sorting by start, if `intervals[i].start < intervals[i-1].end` → conflict.

**Minimum rooms needed** (or minimum resources):
- Use a min-heap of end times.
- Sort by start. For each interval: if heap top (earliest end) <= current start → reuse that room (pop it). Always push current end.
- Answer = heap size at the end.

---

## Pattern 5: Interval Intersection

**When**: find intersection of two sorted interval lists A and B.

**Two-pointer approach**:
- `overlap.start = max(A[i].start, B[j].start)`
- `overlap.end = min(A[i].end, B[j].end)`
- If `overlap.start <= overlap.end` → valid intersection, record it.
- Advance the pointer with the smaller end: `if A[i].end < B[j].end → i++ else j++`

---

## Pattern 6: Non-Overlapping Intervals (Greedy Remove)

**When**: find the minimum number of intervals to remove so none overlap.

**Greedy rule**: sort by end time. Keep an interval only if its start >= last kept end.
- Remove count = total − kept count.
- Equivalent to finding max non-overlapping intervals.

---

## Pattern 7: Sweep Line / Event-Based

**When**: problems involving counts at any point in time (e.g., max concurrent meetings).

**Algorithm**:
1. Create events: `+1` at each start, `-1` at each end.
2. Sort events by time (break ties: end before start if non-inclusive, start before end if inclusive).
3. Sweep through, track running sum — max running sum is the answer.

---

## Key Reminders

| Situation | Formula |
|---|---|
| Intervals overlap | `a.start <= b.end && b.start <= a.end` |
| Merge end | `max(last.end, current.end)` |
| Intersection start/end | `max(a.start, b.start)` / `min(a.end, b.end)` |
| Valid intersection | `start <= end` |
| Advance two-pointer | advance the side with smaller end |
| Min rooms | sort by start + min-heap of ends |
| Max non-overlapping | sort by end, greedy keep |

---

## Common Pitfalls

- **Forgetting `max` when merging**: `last.end = current.end` is wrong when current is contained inside last.
- **Wrong sort key**: sorting by end instead of start (or vice versa) breaks most patterns.
- **Off-by-one on overlap**: `>=` vs `>` depends on whether intervals are open or closed.
- **Two-pointer intersection**: forgetting to advance the pointer with the smaller end leads to infinite loops.
- **Sweep line tie-breaking**: at the same timestamp, process ends before starts if intervals are half-open `[s, e)`.
