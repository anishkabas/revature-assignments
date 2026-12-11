const ph = "https://jsonplaceholder.typicode.com";

async function showDashboard() {
  const id = document.getElementById("uid").value;
  const result = document.getElementById("result");
  result.innerText = "Loading...";

  console.time("Promise.all");
  try {
    const [r1, r2, r3] = await Promise.all([
      fetch(ph + "/users/" + id),
      fetch(ph + "/posts?userId=" + id),
      fetch(ph + "/todos?userId=" + id)
    ]);
    
    if (!r1.ok) throw new Error("User request failed");
    if (!r2.ok) throw new Error("Posts request failed");
    if (!r3.ok) throw new Error("Todos request failed");

    const user = await r1.json();
    const posts = await r2.json();
    const todos = await r3.json();

    result.innerHTML = "<p>" + user.name + " at " + user.company.name + "</p>";
    result.innerHTML += "<p>Posts: " + posts.length + "</p>";
    result.innerHTML += "<p>- " + posts[0].title + "</p>";
    result.innerHTML += "<p>- " + posts[1].title + "</p>";
    result.innerHTML += "<p>- " + posts[2].title + "</p>";

    const done = todos.filter((t) => t.completed).length;
    result.innerHTML += "<p>" + done + " of " + todos.length + " completed</p>";
  } catch (error) {
    result.innerText = "Error: " + error.message;
  } finally {
    console.timeEnd("Promise.all");
  }
}

document.getElementById("buttons").addEventListener("click", showDashboard)