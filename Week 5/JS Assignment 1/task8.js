function countVowels(str) {

  const vowels = ["a", "e", "i", "o", "u"];

  let count = 0;

  for (const ch of str) {

    if (vowels.includes(ch)) {

      count++;

    }
  }
  
  return count;
}


const word = "happy";
console.log(`Vowels = ${countVowels(word)}`);
