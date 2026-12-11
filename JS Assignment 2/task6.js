function loadUsers() {

  const result = document.getElementById("result");
  result.textContent = "Loading...";


  fetch("https://jsonplaceholder.typicode.com/users")

    .then((response) => {
      if (!response.ok) throw new Error("Message: " + response.status);
      return response.json();
    })

    .then((users) => {
      result.textContent = "";
      users.forEach((user) => {
        const card = document.createElement("div");

        card.textContent = `${user.name}, ${user.email}, ${user.address.city}`;
        
        result.appendChild(card);
      });
    })

    .catch((error) => (result.textContent = "Error: " + error.message));
}


document.getElementById("buttonload").addEventListener("click", loadUsers);