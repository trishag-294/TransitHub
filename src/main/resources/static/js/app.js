document.addEventListener('DOMContentLoaded', () => {
  const search = document.getElementById('vehicleSearch');
  const cards = Array.from(document.querySelectorAll('.vehicle-card'));
  const empty = document.getElementById('noVehicles');

  if (search) {
    search.addEventListener('input', () => {
      const query = search.value.trim().toLowerCase();
      let visible = 0;
      cards.forEach(card => {
        const match = (card.dataset.search || '').toLowerCase().includes(query);
        card.hidden = !match;
        if (match) visible++;
      });
      if (empty) empty.hidden = visible !== 0;
    });
  }

  // Prevent selecting a return time that has already passed.
  document.querySelectorAll('input[name="expectedReturnTime"]').forEach(input => {
    const now = new Date();
    now.setMinutes(now.getMinutes() - now.getTimezoneOffset());
    input.min = now.toISOString().slice(0, 16);
  });
});
