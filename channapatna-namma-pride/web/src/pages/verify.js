import { renderArtisan, renderError } from '../components/ui.js';
import { fetchArtisanById } from '../services/api.js';
import confetti from 'canvas-confetti';

export async function verifyToy() {
    const input = document.getElementById('toyIdInput');
    const resultDiv = document.getElementById('verify-result');
    const toyId = input.value.trim();

    if (toyId.length < 6) {
        alert("Enter 6-digit ID (Try 108423)");
        return;
    }

    resultDiv.classList.remove('hidden');
    resultDiv.innerHTML = `
        <div class="text-center py-10">
            <div class="inline-block animate-spin w-16 h-16 border-8 border-red-500 border-t-transparent rounded-full mb-4 shadow-xl"></div>
            <p class="text-xs font-black text-red-600 tracking-[0.3em] animate-pulse">AUTHENTICATING...</p>
        </div>
    `;

    const artisan = await fetchArtisanById(toyId);
    
    if (artisan) {
        renderArtisan(artisan);
        // CELEBRATION!
        confetti({
            particleCount: 200,
            spread: 90,
            origin: { y: 0.7 },
            colors: ['#FF1744', '#FFEA00', '#00E676', '#2979FF', '#FB8C00']
        });
    } else {
        renderError();
    }
}
