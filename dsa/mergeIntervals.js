// Merge Intervals
//
// Given intervals like [[1,3],[2,6],[8,10]], merge the ones that
// overlap: [[1,6],[8,10]]. Touching intervals like [1,4] and [4,5]
// also merge into [1,5].
//
// Idea: sort by start time first. Then walk once, keeping the last
// merged interval. If the next interval starts before (or at) the
// last one's end, they overlap, so extend the end. Otherwise it is
// a new separate interval.
//
// Same thinking as merging busy time windows, e.g. the hours a card
// was active, before checking for gaps.
//
// Time O(n log n) because of the sort, space O(n) for the answer.
function merge(intervals) {
  if (intervals.length === 0) {
    return [];
  }

  // Copy before sorting so the caller's array is not changed.
  const sorted = intervals
    .map(([start, end]) => [start, end])
    .sort((a, b) => a[0] - b[0]);

  const merged = [sorted[0]];

  for (let i = 1; i < sorted.length; i++) {
    const last = merged[merged.length - 1];
    const [start, end] = sorted[i];

    if (start <= last[1]) {
      // Overlap: keep the bigger end.
      last[1] = Math.max(last[1], end);
    } else {
      merged.push([start, end]);
    }
  }
  return merged;
}

module.exports = { merge };
