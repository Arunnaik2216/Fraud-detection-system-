const test = require("node:test");
const assert = require("node:assert/strict");
const { maxArea } = require("./containerWithMostWater");

test("classic example", () => {
  assert.equal(maxArea([1, 8, 6, 2, 5, 4, 8, 3, 7]), 49);
});

test("two lines only", () => {
  assert.equal(maxArea([1, 1]), 1);
});

test("taller lines far apart win", () => {
  assert.equal(maxArea([4, 3, 2, 1, 4]), 16);
});

test("one line holds no water", () => {
  assert.equal(maxArea([5]), 0);
});

test("empty input holds no water", () => {
  assert.equal(maxArea([]), 0);
});
