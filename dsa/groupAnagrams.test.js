const { test } = require("node:test");
const assert = require("node:assert");
const { groupAnagrams } = require("./groupAnagrams");

test("classic example", () => {
  assert.deepStrictEqual(
    groupAnagrams(["eat", "tea", "tan", "ate", "nat", "bat"]),
    [["eat", "tea", "ate"], ["tan", "nat"], ["bat"]]
  );
});

test("empty list", () => {
  assert.deepStrictEqual(groupAnagrams([]), []);
});

test("one word", () => {
  assert.deepStrictEqual(groupAnagrams(["a"]), [["a"]]);
});

test("same letters in different order stay together", () => {
  assert.deepStrictEqual(
    groupAnagrams(["listen", "silent", "hello"]),
    [["listen", "silent"], ["hello"]]
  );
});

test("repeated word is kept", () => {
  assert.deepStrictEqual(groupAnagrams(["ab", "ba", "ab"]), [["ab", "ba", "ab"]]);
});
