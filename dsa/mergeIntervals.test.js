const test = require("node:test");
const assert = require("node:assert/strict");
const { merge } = require("./mergeIntervals");

test("classic example", () => {
  assert.deepEqual(
    merge([[1, 3], [2, 6], [8, 10], [15, 18]]),
    [[1, 6], [8, 10], [15, 18]]
  );
});

test("unsorted input is sorted first", () => {
  assert.deepEqual(merge([[8, 10], [1, 3], [2, 6]]), [[1, 6], [8, 10]]);
});

test("touching intervals merge", () => {
  assert.deepEqual(merge([[1, 4], [4, 5]]), [[1, 5]]);
});

test("one interval inside another", () => {
  assert.deepEqual(merge([[1, 10], [2, 3]]), [[1, 10]]);
});

test("no overlap stays as it is", () => {
  assert.deepEqual(merge([[1, 2], [3, 4]]), [[1, 2], [3, 4]]);
});

test("single interval", () => {
  assert.deepEqual(merge([[5, 7]]), [[5, 7]]);
});

test("empty input", () => {
  assert.deepEqual(merge([]), []);
});

test("caller array is not changed", () => {
  const input = [[2, 6], [1, 3]];
  merge(input);
  assert.deepEqual(input, [[2, 6], [1, 3]]);
});
