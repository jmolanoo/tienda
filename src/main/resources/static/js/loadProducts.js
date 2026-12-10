document.querySelectorAll('.load-more-text').forEach(text => {
    text.addEventListener('click', () => {
        const targetId = text.getAttribute('data-target');
        const container = document.getElementById(targetId);
        const items = container.querySelectorAll(':scope > .col-12');
        let currentIndex = Array.from(items).findIndex(item => item.classList.contains('d-none'));

        if (currentIndex === -1) return;

        for (let i = currentIndex; i < currentIndex + 8 && i < items.length; i++) {
            items[i].classList.remove('d-none');
        }

        if (!Array.from(items).some(item => item.classList.contains('d-none'))) {
            text.style.display = 'none';
        }
    });
});