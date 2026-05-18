import { MOCK_DATA } from '../models/data.js';

export async function fetchArtisanById(id) {
    return new Promise((resolve) => {
        setTimeout(() => {
            resolve(MOCK_DATA.artisans[id] || null);
        }, 1500);
    });
}

export function getToys(category) {
    if (category === 'all') {
        return MOCK_DATA.toys;
    }
    return MOCK_DATA.toys.filter(t => t.category === category);
}

export function getWorkshops() {
    return MOCK_DATA.workshops;
}
