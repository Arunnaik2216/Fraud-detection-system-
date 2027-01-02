function topKFrequent(numbers, k) {
  const count = new Map();
  for (const number of numbers) {
    count.set(number, (count.get(number) || 0) + 1);
  }
  const sorted = [...count.entries()].sort((a, b) => b[1] - a[1]);
  const answer = [];
  for (let i = 0; i < k && i < sorted.length; i++) {
    answer.push(sorted[i][0]);
  }
  return answer;
}

module.exports = { topKFrequent };
