const { test } = require("node:test");
const assert = require("node:assert");
const { threeSum } = require("./threeSum");

test("classic example", () => {
  assert.deepStrictEqual(threeSum([-1, 0, 1, 2, -1, -4]),
    [[-1, -1, 2], [-1, 0, 1]]);
});
test("no triplet", () => {
  assert.deepStrictEqual(threeSum([0, 1, 1]), []);
});
test("all zeros give one triplet, not many duplicates", () => {
  assert.deepStrictEqual(threeSum([0, 0, 0, 0]), [[0, 0, 0]]);
});
test("empty and short arrays", () => {
  assert.deepStrictEqual(threeSum([]), []);
  assert.deepStrictEqual(threeSum([1, 2]), []);
});
test("unsorted input with duplicates", () => {
  assert.deepStrictEqual(threeSum([3, -2, -1, 0, 1, 2, -1]),
    [[-2, -1, 3], [-2, 0, 2], [-1, -1, 2], [-1, 0, 1]]);
});
