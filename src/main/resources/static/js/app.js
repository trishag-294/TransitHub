
document.addEventListener('DOMContentLoaded', () => {

  // ==========================================
  // 1. VEHICLE SEARCH
  // ==========================================

  const search = document.getElementById('vehicleSearch');
  const cards = Array.from(
    document.querySelectorAll('.vehicle-card')
  );
  const empty = document.getElementById('noVehicles');

  if (search) {
    search.addEventListener('input', () => {
      const query = search.value.trim().toLowerCase();
      let visible = 0;

      cards.forEach(card => {
        const match = (card.dataset.search || '')
          .toLowerCase()
          .includes(query);

        card.hidden = !match;

        if (match) visible++;
      });

      if (empty) {
        empty.hidden = visible !== 0;
      }
    });
  }


  // ==========================================
  // 2. EXPECTED RETURN TIME VALIDATION
  // ==========================================

  document
    .querySelectorAll('input[name="expectedReturnTime"]')
    .forEach(input => {

      const now = new Date();

      now.setMinutes(
        now.getMinutes() - now.getTimezoneOffset()
      );

      input.min = now.toISOString().slice(0, 16);
    });


  // ==========================================
  // 3. LIVE RIDE TIMER AND FARE CALCULATIONS
  // ==========================================

  // Format money to two decimal places
  const money = value => {
    return '₹' + value.toFixed(2);
  };

  // Format timer values
  const pad = number => {
    return String(number).padStart(2, '0');
  };


  const updateRideTimers = () => {

    document.querySelectorAll('.live-ride').forEach(panel => {

      // Get booking information from dashboard HTML
      const start = new Date(panel.dataset.start);
      const expected = new Date(panel.dataset.expected);
      const now = new Date();

      // Stop if booking start time is invalid
      if (Number.isNaN(start.getTime())) {
        return;
      }

      // Get vehicle rates
      const rentalRate = Number(panel.dataset.rate || 0);
      const lateRate = Number(panel.dataset.lateRate || 0);

      if (!Number.isFinite(rentalRate) ||
          !Number.isFinite(lateRate)) {
        return;
      }


      // ======================================
      // A. ACTUAL ELAPSED RENTAL TIME
      // ======================================

      const elapsedSeconds = Math.max(
        0,
        Math.floor((now.getTime() - start.getTime()) / 1000)
      );

      const hours = Math.floor(elapsedSeconds / 3600);

      const minutes = Math.floor(
        (elapsedSeconds % 3600) / 60
      );

      const seconds = elapsedSeconds % 60;

      const elapsedDisplay =
        `${pad(hours)}:${pad(minutes)}:${pad(seconds)}`;


      // ======================================
      // B. RUNNING FARE
      // ======================================
      // Based on actual elapsed time.
      // Updates every second.

      const runningFare =
        (elapsedSeconds / 60) * rentalRate;


      // ======================================
      // C. ESTIMATED FARE
      // ======================================
      // Based on the COMPLETE planned rental
      // duration selected by the customer.
      // Does NOT change every second.

      let plannedMinutes = 0;

      if (!Number.isNaN(expected.getTime())) {

        const plannedSeconds = Math.max(
          0,
          (expected.getTime() - start.getTime()) / 1000
        );

        // Round up partial minutes to match
        // the server's billing policy.
        plannedMinutes = Math.ceil(plannedSeconds / 60);
      }

      const estimatedFare =
        plannedMinutes * rentalRate;


      // ======================================
      // D. LATE RETURN FEE
      // ======================================
      // Starts only after expected return time.

      let lateSeconds = 0;

      if (
        !Number.isNaN(expected.getTime()) &&
        now.getTime() > expected.getTime()
      ) {
        lateSeconds = Math.floor(
          (now.getTime() - expected.getTime()) / 1000
        );
      }

      // Charge each started late minute
      const lateMinutes = Math.ceil(lateSeconds / 60);

      const lateFee = lateMinutes * lateRate;


      // ======================================
      // E. ESTIMATED TOTAL
      // ======================================
      // Planned rental fare + late fee, if any.

      const estimatedTotal =
        estimatedFare + lateFee;


      // ======================================
      // F. UPDATE DASHBOARD
      // ======================================

      const elapsedElement =
        panel.querySelector('.ride-elapsed');

      const runningFareElement =
        panel.querySelector('.ride-fare');

      const lateElement =
        panel.querySelector('.ride-late');

      const lateFeeElement =
        panel.querySelector('.ride-late-fee');

      const totalElement =
        panel.querySelector('.ride-total-amount');


      if (elapsedElement) {
        elapsedElement.textContent = elapsedDisplay;
      }

      if (runningFareElement) {
        runningFareElement.textContent = money(runningFare);
      }

      if (lateElement) {
        lateElement.hidden = lateSeconds === 0;
      }

      if (lateFeeElement) {
        lateFeeElement.textContent = money(lateFee);
      }

      if (totalElement) {
        totalElement.textContent = money(estimatedTotal);
      }

    });

  };


  // ==========================================
  // 4. START TIMER
  // ==========================================

  // Immediately calculate values when dashboard loads
  updateRideTimers();

  // Refresh running fare and elapsed time every second
  if (document.querySelector('.live-ride')) {

    window.setInterval(() => {
      updateRideTimers();
    }, 1000);

  }

});
