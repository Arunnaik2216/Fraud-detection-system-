const { test } = require("node:test");
const assert = require("node:assert");
const { topKFrequent } = require("./topKFrequent");

test("classic example", () => {
  assert.deepStrictEqual(topKFrequent([1, 1, 1, 2, 2, 3], 2), [1, 2]);
});

test("one number", () => {
  assert.deepStrictEqual(topKFrequent([1], 1), [1]);
});

test("k equal to different numbers", () => {
  assert.deepStrictEqual(topKFrequent([4, 4, 5, 6, 6, 6], 3), [6, 4, 5]);
});

test("negative numbers", () => {
  assert.deepStrictEqual(topKFrequent([-1, -1, 2], 1), [-1]);
});

test("empty list", () => {
  assert.deepStrictEqual(topKFrequent([], 1), []);
});
