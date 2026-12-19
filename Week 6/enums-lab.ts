export { };


enum Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
}

console.log("UP: "+Direction.UP+", DOWN: "+Direction.DOWN+", LEFT: "+Direction.LEFT+", RIGHT: "+Direction.RIGHT);

enum Priority {
    LOW = 1,
    MEDIUM,
    HIGH
}

enum HttpStatus {
  OK = 200,
  NotFound = 404,
  ServerError = 500,
}

console.log("2. LOW: " + Priority.LOW + ", MEDIUM: " + Priority.MEDIUM + ", HIGH: " + Priority.HIGH + ", HTTP: " + HttpStatus.NotFound);

console.log(Direction[2]);

const prio = 3;
console.log(Priority[prio]);

function isUrgent(prior: Priority): boolean {
  return prior >= Priority.HIGH;
}

console.log(isUrgent(Priority.LOW), isUrgent(Priority.HIGH));


enum OrderStatus {
  Pending = "PENDING",
  Shipped = "SHIPPED",
  Delivered = "DELIVERED",
}

let status: OrderStatus = OrderStatus.Pending;
status = OrderStatus.Shipped;
console.log(status);


function getMessage(stat: OrderStatus): string {
  switch (stat) {
    case OrderStatus.Pending:
      return "Your order is being prepared";
    case OrderStatus.Shipped:
      return "Your order is on the way.";
    case OrderStatus.Delivered:
      return "Your order has arrived";
  }
}

console.log(getMessage(OrderStatus.Shipped));

console.log(Object.values(OrderStatus));
console.log(Object.keys(Direction));
console.log(Object.keys(Direction).filter((key) => isNaN(Number(key))));

function toOrderStatus(input: string): OrderStatus | undefined {
  return Object.values(OrderStatus).find((value) => value === input);
}

console.log("8.", toOrderStatus("DELIVERED"), toOrderStatus("LOST"));


//choose a numeric enum when there is an order to the values
//choose a string enum when the values are distinct states, are better understood as a string, with no need for an ordering
