import { navTo } from './components/navigation.js';
import { verifyToy } from './pages/verify.js';
import { loadCatalog } from './pages/catalog.js';

document.addEventListener('DOMContentLoaded', () => {
    // Attach event listeners for Navigation
    document.getElementById('nav-verify')?.addEventListener('click', () => navTo('verify'));
    document.getElementById('nav-catalog')?.addEventListener('click', () => navTo('catalog'));
    document.getElementById('nav-makers')?.addEventListener('click', () => navTo('makers'));
    document.getElementById('nav-howmade')?.addEventListener('click', () => navTo('howmade'));

    // Verify Button
    const verifyBtn = document.querySelector('#screen-verify button');
    if (verifyBtn) {
        verifyBtn.addEventListener('click', verifyToy);
    }

    // Catalog category buttons
    const catalogButtons = document.querySelectorAll('#screen-catalog .tab-btn');
    catalogButtons.forEach(btn => {
        btn.addEventListener('click', (e) => {
            const categoryText = e.target.textContent.toLowerCase();
            const category = categoryText === 'all' ? 'all' : categoryText;
            loadCatalog(category, e.target);
        });
    });

    // Initialize first screen
    navTo('verify');
});
