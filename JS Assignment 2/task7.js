const loading = document.getElementById("loading");
const result = document.getElementById("result");

function getPost(id) {
  loading.textContent = "Loading...";
  result.textContent = "";

  fetch("https://jsonplaceholder.typicode.com/posts/" + id)
    .then((res) => {
      // Check res.ok ourselves and throw an error that includes the status
      if (!res.ok) {
        throw new Error("HTTP error! Status: " + res.status);
      }
      return res.json();
    })
    .then((post) => {

      const title = document.createElement("h3");
      title.textContent = post.title;
      const body = document.createElement("p");
      body.textContent = post.body;
  
      result.appendChild(title);
      result.appendChild(body);

    })
    .catch((error) => {

      console.log(error.message);
      result.textContent = "Not found";

    })

    .finally(() => {
      loading.textContent = "";
    });
}

document.getElementById("buttonload").addEventListener("click", () => {
  getPost(document.getElementById("pid").value);
});