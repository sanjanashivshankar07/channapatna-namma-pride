import { getWorkshops } from '../services/api.js';

export function loadMakers() {
    const list = document.getElementById('makers-list');
    list.innerHTML = '';

    const workshops = getWorkshops();

    workshops.forEach((ws) => {
        const item = document.createElement('div');
        item.className = 'toy-card p-8 flex items-center space-x-6 hover:bg-yellow-50 transition-all cursor-pointer text-left';
        item.innerHTML = `
            <div class="w-24 h-24 lathe-circle flex-shrink-0 shadow-2xl border-[8px] border-white relative overflow-hidden" style="background: ${ws.color}">
                <div class="absolute inset-0 bg-black/10"></div>
                <i class="fas fa-store text-white text-4xl relative z-10 shadow-lg"></i>
            </div>
            <div class="flex-grow">
                <div class="flex justify-between items-center">
                    <h4 class="font-black text-2xl text-brown-900 tracking-tight leading-none">${ws.name}</h4>
                    <div class="flex items-center bg-yellow-400 px-4 py-2 rounded-2xl text-xs font-black text-white shadow-lg flex-shrink-0">
                        <i class="fas fa-star mr-1.5"></i> ${ws.rating}
                    </div>
                </div>
                <p class="text-sm text-gray-400 font-bold mt-2 uppercase tracking-widest"><i class="fas fa-map-pin mr-2 text-red-500"></i> ${ws.address}</p>
                <div class="mt-6 flex items-center space-x-5">
                    <div class="px-5 py-2 bg-green-500 text-white rounded-2xl text-[10px] font-black tracking-[0.2em] shadow-xl">LIVE NOW</div>
                    <span class="text-sm font-black text-gray-500 uppercase tracking-tighter"><i class="far fa-clock mr-2 text-green-500"></i> ${ws.timings}</span>
                </div>
            </div>
        `;
        list.appendChild(item);
    });
}
