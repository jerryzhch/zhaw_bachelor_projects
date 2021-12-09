function setInList(list, index, value) {
  var result = [...list];
  result[index] = value;
  return result;
}

function setInObject(obj, index, value) {
  var result = { ...obj };
  result[index] = value;
  return result;
}
