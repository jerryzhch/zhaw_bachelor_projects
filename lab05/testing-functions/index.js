function findTag(str) {
  let start;
  let finish;
  for (let i = 0; i < str.length; i++) {
    if (str[i] === '<') {
      start = i;
    } else if (str[i] === '>') {
      finish = i;
      if (start < finish) {
        return str.substring(start + 1, finish);
      }
    }
  }
  return 'No tagged string found';
}
let fibonacci = (n) => {
  if (n < 2) return n;
  else return fibonacci(n - 1) + fibonacci(n - 2);
};
function equal(obj1, obj2) {
  if (obj1 !== null || obj2 !== null) {
    if (typeof obj1 === 'object' && typeof obj2 === 'object') {
      const keys1 = Object.keys(obj1);
      const keys2 = Object.keys(obj2);
      if (keys1.length !== keys2.length) {
        return false;
      }
      for (let key of keys1) {
        if (obj1[key] !== obj2[key]) {
          return false;
        }
      }
      return true;
    } else {
      return obj1 === obj2;
    }
  }
  return false;
}

module.exports = { findTag, fibonacci, equal };
