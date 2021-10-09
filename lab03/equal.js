function equal(obj1, obj2) {
  if (obj1 !== null || obj2 !== null) {
    if (typeof obj1 === "object" && typeof obj2 === "object") {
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

console.log(equal(16, 16));
console.log(equal("hi", "hi"));
console.log(equal({}, {}));
console.log(equal({ a: 1, b: 2 }, { b: 2, a: 1 }));
console.log(equal({ a: 1, b: 2 }, { c: 3, b: 2, a: 1 }));
console.log(equal({ a: {} }, { a: {} }));
let emptyObj = {};
console.log(equal({ a: emptyObj }, { a: emptyObj }));
