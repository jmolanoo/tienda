document.addEventListener("DOMContentLoaded", () => {
  const variantButtons = document.querySelectorAll(".variant-btn");
  const variantIdInput = document.getElementById("variantIdInput");
  const priceContainer = document.getElementById("priceContainer");
  const stockDisplay = document.getElementById("stockDisplay");

  const quantityInput = document.getElementById("quantityInput");
  const hiddenQuantity = document.getElementById("hiddenQuantity");
  const btnPlus = document.getElementById("btnPlus");
  const btnMinus = document.getElementById("btnMinus");

  function updateVariant(btn) {
    const price = btn.getAttribute("data-price");
    const offerPrice = btn.getAttribute("data-offer-price");
    const stock = btn.getAttribute("data-stock");
    const variantId = btn.getAttribute("data-variant-id");

    if (stockDisplay) stockDisplay.textContent = stock ?? '';
    if (variantIdInput) variantIdInput.value = variantId ?? '';

    if (offerPrice && offerPrice !== "null") {
      priceContainer.innerHTML = `
        <h4 class="mb-4 text-dark">
          <span class="text-danger fw-bold fs-5">$ ${offerPrice}</span>
          <span class="text-muted text-decoration-line-through ms-2">$ ${price}</span>
        </h4>
      `;
    } else {
      priceContainer.innerHTML = `
        <h4 class="mb-4 text-dark">
          <span class="fw-bold fs-5">$ ${price}</span>
        </h4>
      `;
    }

    if (quantityInput) quantityInput.value = '1';
    if (hiddenQuantity) hiddenQuantity.value = '1';

    variantButtons.forEach(b => b.classList.remove("border", "border-2", "border-primary"));
    btn.classList.add("border", "border-2", "border-primary");
  }

  variantButtons.forEach(btn => {
    btn.addEventListener("click", () => updateVariant(btn));
  });

  if (variantButtons.length > 0) {
    updateVariant(variantButtons[0]);
  }

  btnPlus.addEventListener("click", () => {
    let value = parseInt(quantityInput.value, 10) || 1;
    const maxStock = parseInt(stockDisplay.textContent, 10) || Infinity;
    if (value < maxStock) {
      value++;
      quantityInput.value = value;
      hiddenQuantity.value = value;
    }
  });

  btnMinus.addEventListener("click", () => {
    let value = parseInt(quantityInput.value, 10) || 1;
    if (value > 1) {
      value--;
      quantityInput.value = value;
      hiddenQuantity.value = value;
    }
  });
});