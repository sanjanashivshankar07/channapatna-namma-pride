import { loadCatalog } from '../pages/catalog.js';
import { loadMakers } from '../pages/makers.js';

export function navTo(screenId) {
    // Scroll to top for better UX
    window.scrollTo({ top: 0, behavior: 'smooth' });

    // Hide all screens
    document.querySelectorAll('.screen').forEach(s => s.classList.remove('active'));
    // Show target screen
    const target = document.getElementById('screen-' + screenId);
    if (target) target.classList.add('active');

    // Update nav icons
    document.querySelectorAll('nav button').forEach(b => {
        b.classList.remove('nav-active');
        b.classList.add('text-gray-300');
    });
    const navBtn = document.getElementById('nav-' + screenId);
    if (navBtn) {
        navBtn.classList.add('nav-active');
        navBtn.classList.remove('text-gray-300');
    }

    // Trigger data loading
    if (screenId === 'catalog') loadCatalog('all');
    if (screenId === 'makers') loadMakers();
}
