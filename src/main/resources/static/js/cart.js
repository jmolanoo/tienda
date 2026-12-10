const buyModal = new bootstrap.Modal(document.getElementById('buyModal'));
  const successModal = new bootstrap.Modal(document.getElementById('successModal'));

  const deleteBtn = document.getElementById('deleteBtn');
  const openBuyBtn = document.getElementById('openBuyModal');

  const checkboxes = document.querySelectorAll('input[name="selectedItems"]');

  function updateButtonsState() {
      const anyChecked = Array.from(checkboxes).some(cb => cb.checked);
      deleteBtn.disabled = !anyChecked;
      openBuyBtn.disabled = !anyChecked;
  }

  checkboxes.forEach(cb => cb.addEventListener('change', updateButtonsState));

  function parsePrice(text) {
      const cleaned = text.replace(/[^0-9.,]/g, '');
      const normalized = cleaned.replace(',', '.');
      return parseFloat(normalized) || 0;
  }

  function updateTotal() {
      let total = 0;
      const anyChecked = Array.from(document.querySelectorAll('input[name="selectedItems"]')).some(cb => cb.checked);

      document.querySelectorAll('.bg-white.rounded-4.p-3.mb-3.d-flex').forEach(item => {
          const checkbox = item.querySelector('input[name="selectedItems"]');
          const quantity = parseInt(item.querySelector('input[name="quantity"]').value) || 1;
          const priceEl = item.querySelector('.item-price');
          const price = parseFloat(priceEl?.dataset.price) || 0;

          if (!anyChecked || checkbox.checked) {
              total += price * quantity;
          }
      });

      document.getElementById('cart-total').innerText = 'Total: $' + total.toLocaleString('es-CO');
  }

  openBuyBtn?.addEventListener('click', function() {
      const selected = Array.from(checkboxes).filter(cb => cb.checked);
      if (selected.length === 0) {
          alert('Selecciona al menos un producto para comprar.');
          return;
      }

      const container = document.getElementById('selectedItemsContainer');
      container.innerHTML = '';
      selected.forEach(item => {
          const input = document.createElement('input');
          input.type = 'hidden';
          input.name = 'selectedItems';
          input.value = item.value;
          container.appendChild(input);
      });

      buyModal.show();
  });

  if (window.location.search.includes('success=true')) {
      successModal.show();
  }

  document.querySelectorAll('.bg-white.rounded-4.p-3.mb-3.d-flex').forEach(item => {
      const input = item.querySelector('input[name="quantity"]');
      const [minusBtn, plusBtn] = item.querySelectorAll('button');

      plusBtn.addEventListener('click', () => { 
          input.value = parseInt(input.value) + 1; 
          updateTotal(); 
          updateButtonsState(); 
      });

      minusBtn.addEventListener('click', () => { 
          if (parseInt(input.value) > 1) input.value--; 
          updateTotal(); 
          updateButtonsState(); 
      });

      const checkbox = item.querySelector('input[name="selectedItems"]');
      checkbox.addEventListener('change', () => { 
          updateTotal(); 
          updateButtonsState(); 
      });
  });

  document.addEventListener('DOMContentLoaded', () => { 
      updateTotal(); 
      updateButtonsState(); 
  });