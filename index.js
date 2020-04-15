let testValues = ["34+62+*", "34+*", "10+00-/"];
let theoryValues = ["DDODDOO"];

theoryValues.forEach((theoryValue) => {
  doKellerAutomatTheory(theoryValue.split(""));
});

console.log("\n");

testValues.forEach((testValue) => {
  console.log("Result:", doKellerAutomatUPN(testValue.split("")), "\n");
});

/**
 * Algorithm of Kellerautomat: Check if Digit or Operator
 * and do the arithmetic calculation
 * @param array input Array of characters
 * @return Integer, if test string had right format, otherwise standard
 * error message
 */
function doKellerAutomatUPN(array) {
  const isOperator = new RegExp("[+*/-]");
  const isNumber = new RegExp("\\d");
  const stack = [];

  console.log("Test String:", array.join(""));
  array.forEach((t) => {
    if (isNumber.test(t)) {
      stack.push(parseInt(t));
    } else if (isOperator.test(t)) {
      stack.push(arithmeticCalculation(stack.pop(), stack.pop(), t));
    } else {
      console.error("Error occured with following test character", t);
    }
    console.log("testCharacter:", t, " Stack:", stack);
  });

  let returnVal = stack.pop();
  return isNaN(returnVal) || "Infinity"
    ? "Sorry, testValue was not accepted"
    : returnVal;
}

/**
 * Theory Algorithm of Kellerautomat: Check if Digit ("D") or Operator ("O")
 * and do the arithmetic calculation
 * @param Array input Array of characters
 * @return Integer, if test string had right format, otherwise standard
 * error message
 */
function doKellerAutomatTheory(array) {
  const stack = [];
  array.forEach((t) => {
    if (t == "D") {
      stack.push(t);
    } else if (t == "O") {
      stack.push(stack.pop() + t + stack.pop());
    } else {
      console.error("Wrong test character:", t);
    }
    console.log("testCharacter:", t, " Stack:", stack);
  });
}

/**
 * Executes the arithmetic operation
 * @param rightNr
 * @param leftNr
 * @param operator
 */
function arithmeticCalculation(rightNr, leftNr, operator) {
  switch (operator) {
    case "+":
      return leftNr + rightNr;
    case "-":
      return leftNr - rightNr;
    case "/":
      try {
        return leftNr / rightNr;
      } catch (error) {
        console.error("Probably 1/0 calculation");
        console.error(error);
      }
    case "*":
      return leftNr * rightNr;
  }
}
