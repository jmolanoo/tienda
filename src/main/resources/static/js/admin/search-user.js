const searchInput = document.getElementById('searchInput');
    const filterItems = document.querySelectorAll('.dropdown-item');
    const tableRows = document.querySelectorAll('#userTableBody tr');
    let currentFilter = 'all';

    function filtrarUsuarios() {
      const query = searchInput.value.toLowerCase();
      tableRows.forEach(row => {
        const name = row.cells[0].textContent.toLowerCase();
        const email = row.cells[1].textContent.toLowerCase();
        const role = row.cells[2].getAttribute('data-role');
        const matchesSearch = name.includes(query) || email.includes(query);
        const matchesFilter = currentFilter === 'all' || role === currentFilter;
        row.style.display = matchesSearch && matchesFilter ? '' : 'none';
      });
    }

    searchInput.addEventListener('input', filtrarUsuarios);

    filterItems.forEach(item => {
      item.addEventListener('click', e => {
        e.preventDefault();
        filterItems.forEach(i => i.classList.remove('active'));
        item.classList.add('active');
        currentFilter = item.getAttribute('data-filter');
        filtrarUsuarios();
      });
    });