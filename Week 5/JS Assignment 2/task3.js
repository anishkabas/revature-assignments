const orderJSON = '{"orderId": 1042, "customer": {"name": "Ravi", "city": "Pune"},' +
'"items": [{"item": "Pen", "price": 20, "qty": 5},' +
  '{"item": "Book", "price": 350, "qty": 2},' +
  '{"item": "Bag", "price": 900, "qty": 1}]}';

//turn string into an object using parse
const order = JSON.parse(orderJSON);

//print name + ciy
console.log("Customer:", order.customer.name, "-", order.customer.city);

//print each item
const lines = order.items.map(i => `${i.item} × ${i.qty} = ₹${i.price * i.qty}`);

lines.forEach(line => console.log(line));

//use reduce
const total = order.items.reduce((sum, i) => sum+i.price*i.qty, 0);
console.log("Order total: "+total);

order.status = "Placed order";

console.log(JSON.stringify(order, null, 2));