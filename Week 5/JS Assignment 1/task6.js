function reverseString(s) {
  let reverse = "";
  for (const c of s) {

    reverse = c + reverse;
    
  }
  return reverse;
}

const str = "ani";
console.log(`Reverse: "${reverseString(str)}"`);
