const stock = { pen: 10, book: 3, bag: 0 };

//create a new promise
function checkStock(item, qty) {
  return new Promise((resolve, reject) => {
    setTimeout(() => {  
      if (stock[item] >= qty) {
        resolve(`${qty} ${item}s available`);
      } else {
        reject(new Error("Out of stock: " + item));
      }
    }, 1000);
  });
}

//check with 3 items that use then, catch, finally
console.log("Checking stock...");
checkStock("pen", 3).then((message) => console.log(message)).catch((error) => console.log(error.message)).finally(() => console.log("Pen done"));

checkStock("book", 5).then((message) => console.log(message)).catch((error) => console.log(error.message)).finally(() => console.log("Book done"));

checkStock("bag", 2).then((message) => console.log(message)).catch((error) => console.log(error.message)).finally(() => console.log("Bag done"));