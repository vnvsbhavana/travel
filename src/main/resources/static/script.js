function loadCategory(category) {
    fetch(`/api/destinations/category/${category}`)
        .then(res => res.json())
        .then(data => {
            const container = document.getElementById("places");
            container.innerHTML = '';
            data.forEach(place => {
                const card = `
          <div class="card">
            <h3>${place.name}</h3>
            <img src="${place.imageUrl}" width="200">
            <p>${place.description}</p>
            <p>Ticket: $${place.ticketPrice} | Food: $${place.foodCost}</p>
          </div>
        `;
                container.innerHTML += card;
            });
        });
}
function toggleDetails() {
    const details = document.getElementById("ny-details");
    details.classList.toggle("hidden");
}