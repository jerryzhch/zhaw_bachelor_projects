var findTag = (str) => {
  let start;
  let finish;
  for (let i = 0; i < str.length; i++) {
    if (str[i] === "<") {
      start = i;
    } else if (str[i] === ">") {
      finish = i;
      if (start < finish) {
        return str.substring(start + 1, finish);
      }
    }
  }
  return "No tagged string found";
};

console.log(findTag("<header>Text</header"));
console.log(findTag("blabla <br> blabla"));
