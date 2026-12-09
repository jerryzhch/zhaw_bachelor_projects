const fs = require("fs");
const readline = require("readline");
const csv = require("csvtojson");

if (process.argv.length !== 4) {
  console.log("Wrong amount of parameters");
  process.exit(1);
}
var rl = readline.createInterface({
  input: fs.createReadStream(process.argv[2]),
  output: process.stdout,
  terminal: false,
});

fs.stat(process.argv[2], (err, stats) => {
  if (err) {
    console.log(err);
    process.exit(1);
  }
  console.log("Filesize: " + stats.size);
  console.log(`File Data Last Modified: ${stats.mtime}`);
  let linesCount = 0;
  rl.on("line", function (line) {
    linesCount++; // on each linebreak, add +1 to 'linesCount'
  });
  rl.on("close", function () {
    console.log("File lines: " + linesCount); // print the result when the 'close' event is called

    const startTime = Date.now();
    let data = fs.readFileSync("./csv/population.csv", "utf-8");
    const endTime = Date.now() - startTime;

    console.log("Time used to read file: " + endTime + " ms");

    let jsonData = [];
    csv()
      .fromString(data)
      .then((jsonObj) => {
        fs.writeFileSync(process.argv[3].toString(), JSON.stringify(jsonObj));
        jsonData.push(jsonObj);
      });
  });
});
