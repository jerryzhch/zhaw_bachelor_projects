const https = require("https");

const get = async (url) => {
  return new Promise((resolve) => {
    https.get(url, (result) => {
      let data = "";

      result.on("data", (chunk) => {
        data += chunk;
      });
      result.on("end", () => {
        resolve(JSON.parse(data));
      });
    });
  });
};
async function start() {
  const city = process.argv[2];
  const temperature = await get(`https://wttr.in/${city}?format=j1`);
  console.log(
    `In ${city} ist es ${temperature["current_condition"][0]["temp_C"]} °C`
  );
}

start();
