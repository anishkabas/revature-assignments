function factorial(n) {

  let result = 1;

  for (let i = 1; i <= n; i++) {
    
    result = result * i;
  }


  return result;
}


const fn = 5;


console.log(`The factorial is ${factorial(fn)}`);
