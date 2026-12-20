const newPost = {
  title: "Hello",
  body: "This is newPost",
  userId: 1
};

fetch("https://jsonplaceholder.typicode.com/posts", {
  method: "POST",
  headers: { 
    "Content-Type": "application/json" 
},
  body: JSON.stringify(newPost)
})
  .then((res) => {
    console.log("Message:", res.status);

    if (!res.ok) {

      throw new Error("Message: " + res.status);

    }
    return res.json();
  })
  .then((data) => {

    console.log("Data:", data);
    console.log("ID:", data.id);
    
  })
  .catch((error) => console.log("Error:", error.message));
