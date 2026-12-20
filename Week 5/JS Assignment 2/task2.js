//try catch block to check for valid json
function isValidJSON(text) {
  try {
    JSON.parse(text);
    return true;
  } catch (error) {
    console.log("Error message:", error.message);
    return false;
  }
}

console.log(isValidJSON('{"name": "Asha", "age": 25}'));   

console.log(isValidJSON("{'name': 'Asha'}")); //doesn' work

console.log(isValidJSON('{"name": "Asha", "age": 25,}')); //doesn't work
console.log(isValidJSON('[1, 2, 3]'));    

console.log(isValidJSON('{name: "Asha"}')); //doesn't work