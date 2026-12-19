export {};

const student: [number, string, number] = [101, "Amit", 85];

console.log(student[0]);
console.log(student[1]);
console.log(student[2]);

const [id, name, marks] = student;

console.log(`Student name: ${name.toUpperCase()}`);
