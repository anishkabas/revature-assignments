const loading = document.getElementById("loading");
const result = document.getElementById("result");

async function getPostAsync(id) {
  loading.textContent = "Loading...";
  result.textContent = "";

  try {
    const res = await fetch("https://jsonplaceholder.typicode.com/posts/" + id);
    if (!res.ok) {
      throw new Error("Erro: " + res.status);
    }
    const post = await res.json();

    const title = document.createElement("h3");
    title.textContent = post.title;
    const body = document.createElement("p");
    body.textContent = post.body;
    result.appendChild(title);
    result.appendChild(body);
  } catch (error) {
    console.log(error.message);
    result.textContent = "Error";
  } finally {
    loading.textContent = "";
  }
}

async function loadThreePosts() {
  for (const id of [1, 2, 3]) {
    const res = await fetch("https://jsonplaceholder.typicode.com/posts/" + id);
    const post = await res.json();
    console.log("Post " + id + ":", post.title);
  }
}

document.getElementById("buttonload").addEventListener("click", () => {
  getPostAsync(document.getElementById("pid").value);
});
document.getElementById("button123load").addEventListener("click", loadThreePosts);
