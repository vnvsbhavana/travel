let destinations = [];

function loadDestinations() {
    fetch('/api/destinations')
        .then(res => res.json())
        .then(data => {
            destinations = data;
            const list = document.getElementById("destinationList");
            list.innerHTML = '';
            data.forEach(dest => {
                list.innerHTML += `
          <label>
            <input type="checkbox" value="${dest.id}">
            ${dest.name} - Ticket: $${dest.ticketPrice}, Food: $${dest.foodCost}, Travel: $${dest.travelCost}
          </label><br>
        `;
            });
        });
}

function calculateBudget() {
    const selectedIds = Array.from(document.querySelectorAll('input[type="checkbox"]:checked')).map(cb => +cb.value);
    let total = 0;

    selectedIds.forEach(id => {
        const dest = destinations.find(d => d.id === id);
        if (dest) {
            total += dest.ticketPrice + dest.foodCost + dest.travelCost;
        }
    });

    document.getElementById("budgetOutput").innerText = "Estimated Trip Budget: $" + total.toFixed(2);
}
