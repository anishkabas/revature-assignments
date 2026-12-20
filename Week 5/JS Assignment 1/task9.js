const student = {
  name: "ani",
  roll: 21,
  marks: [60, 70, 80],


  average() {
    const total = this.marks.reduce((sum, m) => sum + m, 0);
    return total/this.marks.length;
  },


};

console.log(`Name = ${student.name}`);
console.log(`Roll = ${student.roll}`);
console.log(`Marks = ${student.marks}`);
console.log(`Avg = ${student.average()}`);
