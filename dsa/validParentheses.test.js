const test = require("node:test");
const assert = require("node:assert/strict");
const { isValid } = require("./validParentheses");

test("simple pair", () => {
  assert.equal(isValid("()"), true);
});

test("all three types side by side", () => {
  assert.equal(isValid("()[]{}"), true);
});

test("nested brackets close inside first", () => {
  assert.equal(isValid("{[()]}"), true);
});

test("wrong closing type", () => {
  assert.equal(isValid("(]"), false);
});

test("crossed brackets are not valid", () => {
  assert.equal(isValid("([)]"), false);
});

test("opening bracket never closed", () => {
  assert.equal(isValid("(()"), false);
});

test("closing bracket with nothing open", () => {
  assert.equal(isValid(")"), false);
});

test("empty string is valid", () => {
  assert.equal(isValid(""), true);
});
