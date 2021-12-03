import renderSJDON from './renderSJDON.js';

const element = ['div', { style: 'background: salmon' }, ['h1', 'Hello World'], ['h2', { style: 'text-align:right' }, 'from our library']];
let appRoot = document.getElementById('app');
const ret = renderSJDON(element, appRoot);

console.log(ret);
