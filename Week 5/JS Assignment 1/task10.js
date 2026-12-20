class Employee {



  constructor(name, id, salary) {
    this.name = name;
    this.id = id;
    this.salary = salary;
  }


  displayDetails() {
    console.log(`Name: ${this.name}, ID: ${this.id}, Salary: ${this.salary}`);
  }
}

class PermanentEmployee extends Employee {

  constructor(name, id, salary, bonus) {
    super(name, id, salary);
    this.bonus = bonus;

  }

  displayDetails() {
    console.log(`Name: ${this.name}, ID: ${this.id}, Salary: ${this.salary}, Bonus: ${this.bonus}, full salary: ${this.salary + this.bonus}`);
  }
}

const emp = new Employee("Ani", 3, 100);
const permEmp = new PermanentEmployee("Ani2", 4, 200, 20);

emp.displayDetails();

permEmp.displayDetails();
