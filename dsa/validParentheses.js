// Valid Parentheses
//
// Given a string of brackets like "()[]{}", say if every opening
// bracket is closed by the same type, in the correct order.
// "([)]" is wrong because ] tries to close ( first.
//
// Idea: stack (last in, first out). Push every opening bracket.
// When a closing bracket comes, it must match the bracket on
// top of the stack, because that was opened most recently.
// At the end the stack must be empty, otherwise something
// was opened and never closed.
//
// Time O(n), space O(n) for the stack in the worst case
// (a string of only opening brackets).
function isValid(s) {
  const closingFor = { "(": ")", "[": "]", "{": "}" };
  const stack = [];

  for (const ch of s) {
    if (closingFor[ch]) {
      stack.push(ch);
    } else {
      const opened = stack.pop();
      if (!opened || closingFor[opened] !== ch) {
        return false;
      }
    }
  }
  return stack.length === 0;
}

module.exports = { isValid };
