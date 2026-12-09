let factorial = (n) => {
  let fac = BigInt(1);
  for (let i = 2; i <= n; i++) {
    fac = fac * BigInt(i);
  }
  return fac;
};
console.log(factorial(10));
console.log(factorial(50n));
