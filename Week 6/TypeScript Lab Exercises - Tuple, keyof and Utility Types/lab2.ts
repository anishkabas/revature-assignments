export {};

interface Product {


    id: number;
    name: string;
    price: number;
    category: string;

}

type ProductKeys = keyof Product;

const laptop: Product = { 
    
    id: 1, 
    name: "Laptop", 
    price: 55000, 
    category: "Electronics" };


function displayProductProperty(product: Product, key: ProductKeys): void {
    console.log(`Property: ${key}`);

    console.log(`Value: ${product[key]}`);
}

displayProductProperty(laptop, "name");

console.log();

displayProductProperty(laptop, "price");
