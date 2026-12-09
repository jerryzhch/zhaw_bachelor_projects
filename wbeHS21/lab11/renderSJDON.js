function renderSJDON(element, node) {
  node.appendChild(createSJDONElement(element));
  return createSJDONElement(element);
}

function createSJDONElement(element) {
  let newNode;
  for (let i = 0; i < element.length; i++) {
    const current = element[i];
    if (i == 0) {
      newNode = document.createElement(current);
      continue;
    }
    if (Array.isArray(current)) {
      newNode.appendChild(renderSJDON(current));
      continue;
    }
    if (typeof current === 'string' || current instanceof String) {
      newNode.appendChild(document.createTextNode(current));
      continue;
    }
    if (typeof current === 'object' && !Array.isArray(current)) {
      console.log(current);
      for (item in current) {
        newNode.setAttribute(item, current[item]);
      }
      continue;
    }
  }

  return newNode;
}

export default renderSJDON;
