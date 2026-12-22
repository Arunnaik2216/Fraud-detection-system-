const test = require('node:test');
const assert = require('node:assert');
const { longestSubstring } = require('./longestSubstring');

test('abcabcbb -> 3 (abc)', () => {
  assert.strictEqual(longestSubstring('abcabcbb'), 3);
});

test('bbbbb -> 1 (b)', () => {
  assert.strictEqual(longestSubstring('bbbbb'), 1);
});

test('pwwkew -> 3 (wke)', () => {
  assert.strictEqual(longestSubstring('pwwkew'), 3);
});

test('empty string -> 0', () => {
  assert.strictEqual(longestSubstring(''), 0);
});

test('all different -> full length', () => {
  assert.strictEqual(longestSubstring('abcdef'), 6);
});
