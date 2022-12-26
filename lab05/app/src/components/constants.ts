export const baseUrl = "http://localhost:8080/Connections";

export const calcDepartureTime = (date: Date) => {
  const hours = ("0" + date.getHours()).slice(-2);
  const minutes = ("0" + date.getMinutes()).slice(-2);
  let resultString = `${date.getFullYear()}-${date.getMonth()}-${date.getDate()}T${hours}:${minutes}`;
  return resultString;
};
