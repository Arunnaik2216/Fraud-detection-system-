// Container With Most Water
//
// heights[i] is a vertical line at position i. Pick two lines and
// the water between them: area = distance * smaller height.
//
// Idea: two pointers, one at each end (widest container first).
// The smaller line limits the height, so moving the taller line
// can only shrink the width without helping the height. Move the
// smaller line inward instead and hope for a taller one.
//
// Time O(n), space O(1).
function maxArea(heights) {
  let left = 0;
  let right = heights.length - 1;
  let best = 0;

  while (left < right) {
    const height = Math.min(heights[left], heights[right]);
    best = Math.max(best, height * (right - left));

    if (heights[left] < heights[right]) {
      left++;
    } else {
      right--;
    }
  }
  return best;
}

module.exports = { maxArea };
