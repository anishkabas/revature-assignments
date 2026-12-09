const numbers = [12, 5, 8, 21, 3];

const sum = numbers.reduce((total, n) => total + n, 0);


const max = Math.max(...numbers);

const even = numbers.filter(n => n % 2 === 0);



console.log(`Sum of elements" =" ${sum}`);


console.log(`Largest element= ${max}`);


console.log(`Even numbers: ${even}`);
