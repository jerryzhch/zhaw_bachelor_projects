function isPrime(n) {
  // O(n)
  for (var i = 2; i < n; i++) {
    if (n % i == 0) return false;
  }
  return n > 1;
}

function isPrime_squared(n) {
  // O(sqrt(n))
  const s = Math.sqrt(n);
  for (var i = 2; i < s; i++) {
    if (n % i == 0) return false;
  }
  return n > 1;
}
