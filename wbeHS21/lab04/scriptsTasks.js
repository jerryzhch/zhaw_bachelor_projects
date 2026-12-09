require("./scripts.js");
// console.log(SCRIPTS[0]);

// 3a
console.log("3a");
function oldAndLiving(scripts) {
  return scripts.filter((script) => script.year < 0 && script.living);
}
// console.log(oldAndLiving(SCRIPTS));

// 3b
console.log("3b");
let sum = (r, a) => r.map((b, i) => a[i] + b);
function numberOfCodes(script) {
  return script.ranges.reduce(sum).reduce((a, b) => b - a);
}
// console.log(numberOfCodes(SCRIPTS[3]));

const numberOfCodesFunc = ({ ranges }) => ranges.reduce((curr, [from, to]) => curr + to - from, 0);

// console.log(numberOfCodesFunc(SCRIPTS[3]));

// 4a
console.log("4a");
function scriptOfSample(charSample, scripts) {
  let found = "unknown";
  const charSampleCode = charSample.codePointAt(0);
  scripts.forEach((script) => {
    script.ranges.forEach((range) => {
      if (range[0] <= charSampleCode && range[1] >= charSampleCode) {
        found = script["name"];
      }
    });
  });
  return found;
}
console.log(scriptOfSample("A", SCRIPTS));
console.log(scriptOfSample("英", SCRIPTS));
console.log(scriptOfSample("я", SCRIPTS));

// 4b
console.log("4b");

function scriptsInString(string, scripts) {
  let result = {};
  for (let i = 0; i < string.length; i++) {
    let charType = scriptOfSample(string[i], scripts);
    result[charType] = result[charType] ? result[charType] + 1 : 1;
  }
  return result;
}
console.log(scriptsInString('英国的狗说 "JavaScript", "тяв"', SCRIPTS));

// 4c
console.log(scriptsInString("https://pоstfinance.ch", SCRIPTS));
// woher hat er das cyrillic
