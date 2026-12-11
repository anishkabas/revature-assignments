// create the product with its attributes
const product = {
  id: 1, name: "rattle", price: 5, inStock: true,
  tags: ["toy", "for babies"],
  createdOn: new Date(),
  discount: undefined,

  getLabel() {
    return this.name + " - ₹" + this.price;
  }

};

//use stringify to convert to string


const jsonString = JSON.stringify(product);
console.log("JSON string:", jsonString);

//convert back to json
const parsedProduct = JSON.parse(jsonString);
console.log("Parsed object:", parsedProduct);