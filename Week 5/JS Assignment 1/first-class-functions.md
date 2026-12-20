
Prompt:
You are a mentor to a student that is familiar with Javascript but not with first-class functions. please carefully explain the concept of first-class functions. Be clear and concise without explaining too much, but make sure you include the most important details. Output it as 2 or 3 paragraphs with 2 or 3 code examples in between.


Response:
A language has first-class functions when it treats functions like any other value. In JavaScript, that means a function is just another kind of data, like a number or a string. You can store it in a variable, put it in an array or object, pass it into another function, and return it from one. The function keyword (or an arrow) simply creates a value, and the name you give it is just a variable holding that value. Notice that when you refer to a function without parentheses, you're talking about the function itself; adding () is what actually calls it.

javascript
const greet = function (name) {
  return `Hello, ${name}!`;
};

const sayHi = greet;          // copy the function value into another variable
console.log(sayHi("Ada"));    // "Hello, Ada!"

const tools = [greet, Math.sqrt]; // functions stored in an array
console.log(tools[1](16));        // 4

The most practical consequence is that you can pass functions as arguments. A function that accepts another function (or returns one) is called a higher-order function, and the function you pass in is often called a callback. This lets you separate what to do from how to repeat or organize it. You've likely already used this with map, filter, forEach, and setTimeout without necessarily thinking of it as a language feature.

javascript
function applyTwice(fn, value) {
  return fn(fn(value));
}

const double = (n) => n * 2;
console.log(applyTwice(double, 5)); // 20

// Built-in examples of the same idea:
[1, 2, 3].map((n) => n + 1);        // [2, 3, 4]

Functions can also be returned from other functions, and the returned function "remembers" the variables from where it was created. This is called a closure. It's what lets you build customized functions on the fly, such as a function factory that bakes in a setting for later use. Together, these ideas (storing, passing, and returning functions) are the foundation of callbacks, event handlers, promises, and much of modern JavaScript's functional style.

javascript
function makeMultiplier(factor) {
  return (n) => n * factor; // remembers `factor`
}

const triple = makeMultiplier(3);
console.log(triple(7)); // 21
