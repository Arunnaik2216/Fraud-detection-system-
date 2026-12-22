// Longest Substring Without Repeating Characters
//
// Idea: sliding window. Keep a window [left, right] with no repeated
// character inside it. Move right one step at a time. If the new
// character was already seen inside the window, jump left to just
// after its last position. The answer is the biggest window size.
//
// Time O(n), space O(n) for the last-seen map.
function longestSubstring(s) {
  const lastSeen = new Map();
  let left = 0;
  let best = 0;

  for (let right = 0; right < s.length; right++) {
    const ch = s[right];
    if (lastSeen.has(ch) && lastSeen.get(ch) >= left) {
      left = lastSeen.get(ch) + 1;
    }
    lastSeen.set(ch, right);
    best = Math.max(best, right - left + 1);
  }
  return best;
}

module.exports = { longestSubstring };
