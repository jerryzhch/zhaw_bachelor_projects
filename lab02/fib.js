function fibo_rec(n) {
  if (n == 0) return 0;
  else if (n == 1) return 1;
  else if (n > 1) return fibo_rec(n - 1) + fibo_rec(n - 2);
}
console.time("fibo_rec");
console.log(fibo_rec(30));
console.timeEnd("fibo_rec");

function fibo_it(n) {
  let array = [0, 1];
  for (let i = 2; i < n + 1; i++) {
    array.push(array[i - 2] + array[i - 1]);
  }
  return array[n];
}

console.time("fibo_it");
console.log(fibo_it(30));
console.timeEnd("fibo_it");

function fibo_formula(n) {
  return Math.round(Math.pow((1 + Math.sqrt(5)) / 2, n) / Math.sqrt(5));
}

console.time("fibo_formula");
console.log(fibo_formula(30));
console.timeEnd("fibo_formula");

// 1+sqrt(5) nennt man G, was für "Goldener Schnitt" steht

//4 d)
function fibo_formula_bigInt(n) {
  return BigInt(Math.round(Math.pow((1 + Math.sqrt(5)) / 2, n) / Math.sqrt(5)));
}

// 5
