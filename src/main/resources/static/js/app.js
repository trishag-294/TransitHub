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

  // Live display only: the server independently calculates and stores the final bill.
  const money = value => '₹' + value.toFixed(2);
  const updateRideTimers = () => {
    document.querySelectorAll('.live-ride').forEach(panel => {
      const start = new Date(panel.dataset.start);
      const expected = new Date(panel.dataset.expected);
      const now = new Date();
      if (Number.isNaN(start.getTime())) return;

      const elapsedSeconds = Math.max(0, Math.floor((now - start) / 1000));
      const elapsedMinutes = Math.max(1, Math.ceil(elapsedSeconds / 60));
      const hours = Math.floor(elapsedSeconds / 3600);
      const minutes = Math.floor((elapsedSeconds % 3600) / 60);
      const seconds = elapsedSeconds % 60;
      const pad = n => String(n).padStart(2, '0');
      const rentalRate = Number(panel.dataset.rate || 0);
      const lateRate = Number(panel.dataset.lateRate || 0);
      const rentalFare = elapsedMinutes * rentalRate;
      const lateMinutes = !Number.isNaN(expected.getTime()) && now > expected
        ? Math.ceil((now - expected) / 60000) : 0;
      const lateFee = lateMinutes * lateRate;

      panel.querySelector('.ride-elapsed').textContent = `${pad(hours)}:${pad(minutes)}:${pad(seconds)}`;
      panel.querySelector('.ride-fare').textContent = money(rentalFare);
      panel.querySelector('.ride-late').hidden = lateMinutes === 0;
      panel.querySelector('.ride-late-fee').textContent = money(lateFee);
      panel.querySelector('.ride-total-amount').textContent = money(rentalFare + lateFee);
    });
  };
  updateRideTimers();
  if (document.querySelector('.live-ride')) window.setInterval(updateRideTimers, 1000);
});
