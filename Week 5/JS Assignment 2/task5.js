//function 1: return user
function login(username) {

  return new Promise((resolve, reject) => {
    setTimeout(() => {
      if (username === "") {

        reject(new Error("Username cannot be empty"));

      } else {

        resolve({ id: 1, name: username });

      }
    }, 500);

  });
}

//function 2: return cart items
function getCart(user) {

  return new Promise((resolve) => {

    setTimeout(() => {
      resolve([{item: "A", price: 1},{item: "B", price: 2}]);
    }, 500);

  });
}

//function 3: return num of items and total
function placeOrder(cart) {

  return new Promise((resolve) => {
    setTimeout(() => { const total = cart.reduce((sum, c) => sum + c.price, 0);
      resolve(`${cart.length} items, cost ₹${total}`);
    }, 500);

  });
  
}

