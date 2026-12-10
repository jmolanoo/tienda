document.addEventListener("DOMContentLoaded", () => {
  const searchInput = document.getElementById("searchInput");
  const filterMenu = document.getElementById("filterMenu");
  const filterItems = filterMenu.querySelectorAll(".dropdown-item");
  let activeCategory = "all";

  document.addEventListener("show.bs.modal", () => {
    document.querySelectorAll(".dropdown-menu.show").forEach(d => d.classList.remove("show"));
  });

  function getTableRows() {
    return document.querySelectorAll("#todosBody tr");
  }

  function filterTable() {
    const searchTerm = searchInput.value.trim().toLowerCase();

    getTableRows().forEach(row => {
      const name = row.querySelector("td:nth-child(2)")?.textContent.toLowerCase() || "";
      const category = row.querySelector("td:nth-child(3)")?.textContent.toLowerCase() || "";
      const categoryId = row.querySelector("td:nth-child(3)")?.getAttribute("data-category-id") || "";

      const matchesSearch = name.includes(searchTerm) || category.includes(searchTerm);
      const matchesCategory = activeCategory === "all" || categoryId === activeCategory;

      row.style.display = (matchesSearch && matchesCategory) ? "" : "none";
    });
  }

  searchInput.addEventListener("input", filterTable);

  filterItems.forEach(item => {
    item.addEventListener("click", e => {
      e.preventDefault();

      filterItems.forEach(i => i.classList.remove("active"));
      item.classList.add("active");

      activeCategory = item.dataset.filter;
      filterTable();
    });
  });

  filterTable();
});