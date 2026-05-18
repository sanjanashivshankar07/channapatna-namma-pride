import { getToys } from '../services/api.js';

export function loadCatalog(category, btn) {
    if (btn) {
        document.querySelectorAll('.tab-btn').forEach(b => b.classList.remove('active'));
        btn.classList.add('active');
    }

    const list = document.getElementById('catalog-list');
    list.innerHTML = `
        <div class="col-span-2 py-20 text-center">
            <div class="inline-block animate-spin w-10 h-10 border-4 border-yellow-400 border-t-transparent rounded-full"></div>
        </div>
    `;

    const toys = getToys(category);

    setTimeout(() => {
        list.innerHTML = '';
        toys.forEach((toy) => {
            const card = document.createElement('div');
            card.className = 'toy-card group';
            card.innerHTML = `
                <div class="h-48 flex items-center justify-center relative overflow-hidden" style="background: ${toy.color}">
                    <i class="fas ${toy.icon} text-8xl text-black/10 group-hover:scale-125 transition-all duration-700 group-hover:rotate-12"></i>
                    <div class="absolute top-4 right-4 gi-badge !bg-white/95 !text-green-700 shadow-md !px-3 !py-1 !text-[10px] border-none">GI AUTHENTIC</div>
                </div>
                <div class="p-6 bg-white border-t-4 border-gray-50 text-left">
                    <h4 class="font-black text-lg text-brown-900 truncate uppercase tracking-tighter leading-none">${toy.name}</h4>
                    <div class="flex justify-between items-center mt-5">
                        <p class="text-2xl font-black text-red-600">₹${toy.price}</p>
                        <div class="w-12 h-12 lathe-circle bg-gray-50 group-hover:bg-red-500 group-hover:text-white transition-all shadow-inner group-hover:shadow-lg">
                            <i class="fas fa-shopping-basket text-sm"></i>
                        </div>
                    </div>
                </div>
            `;
            list.appendChild(card);
        });
    }, 400);
}
