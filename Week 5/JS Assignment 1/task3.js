const n1 = 12;
const n2 = 45;
const n3 = 30;
let largestnum;

if (n1 > n2) {

  if (n1 > n3) {

    largestnum = n1;

  } else {

    largestnum = n3;

  }

} else {

  if (n3 > n2) {

    largestnum = n3;

  } else {
    largestnum = n2;
  }
}
console.log(`The largest number is ${largestnum}`);
