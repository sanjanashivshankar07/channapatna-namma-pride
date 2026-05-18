// --- HYPER-VIBRANT DATA CONFIGURATION ---
const MOCK_DATA = {
    artisans: {
        "108423": { "id": "108423", "name": "Raju Shilpi", "nameKannada": "ರಾಜು ಶಿಲ್ಪಿ", "village": "Channapatna Bazaar", "experience": "22 years", "toyName": "Rocking Horse", "toyId": "108423" },
        "209871": { "id": "209871", "name": "Lakshmi Devi", "nameKannada": "ಲಕ್ಷ್ಮೀ ದೇವಿ", "village": "Arunodaya Colony", "experience": "18 years", "toyName": "Nesting Dolls", "toyId": "209871" },
        "334590": { "id": "334590", "name": "Govinda Rao", "nameKannada": "ಗೋವಿಂದ ರಾವ್", "village": "Artisan Cluster", "experience": "31 years", "toyName": "Animal Puzzle", "toyId": "334590" },
        "415267": { "id": "415267", "name": "Savitha Kumari", "nameKannada": "ಸವಿತಾ ಕುಮಾರಿ", "village": "Heritage Cluster", "experience": "14 years", "toyName": "Spinning Top", "toyId": "415267" },
        "567834": { "id": "567834", "name": "Manjunath S.", "nameKannada": "ಮಂಜುನಾಥ್ ಎಸ್.", "village": "Craft Hub", "experience": "26 years", "toyName": "Elephant Family", "toyId": "567834" }
    },
    workshops: [
        { "name": "Raju Arts & Crafts", "address": "14, Bazaar St, Channapatna", "rating": 4.9, "timings": "9am–6pm", "color": "#FF1744" },
        { "name": "Lakshmi Workshop", "address": "32, Ramanagara Rd", "rating": 4.8, "timings": "8am–7pm", "color": "#FFEA00" },
        { "name": "Shilpi Heritage", "address": "Old Town, Temple Sq.", "rating": 5.0, "timings": "10am–5pm", "color": "#00E676" },
        { "name": "Namma Toys Co-op", "address": "Industrial Area, Unit 7", "rating": 4.7, "timings": "9am–8pm", "color": "#FB8C00" },
        { "name": "Heritage Wood Works", "address": "Craft Village Rd", "rating": 4.9, "timings": "9am–6pm", "color": "#5D4037" }
    ],
    toys: [
        { "name": "Rocking Horse", "category": "animals", "price": "850", "icon": "fa-horse-head", "color": "#FFF9C4" },
        { "name": "Nesting Dolls", "category": "dolls", "price": "1200", "icon": "fa-people-group", "color": "#FFEBEE" },
        { "name": "Elephant Family", "category": "animals", "price": "1500", "icon": "fa-elephant", "color": "#E8F5E9" },
        { "name": "Spinning Top", "category": "puzzles", "price": "150", "icon": "fa-spinner", "color": "#E3F2FD" },
        { "name": "Animal Puzzle", "category": "puzzles", "price": "450", "icon": "fa-puzzle-piece", "color": "#F3E5F5" }
    ]
};

// --- CORE FUNCTIONS ---

function navTo(screenId, btn) {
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

async function verifyToy() {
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

    // Simulate database delay with higher energy
    setTimeout(() => {
        const artisan = MOCK_DATA.artisans[toyId];
        if (artisan) {
            renderArtisan(artisan);
            // CELEBRATION!
            if (typeof confetti === 'function') {
                confetti({
                    particleCount: 200,
                    spread: 90,
                    origin: { y: 0.7 },
                    colors: ['#FF1744', '#FFEA00', '#00E676', '#2979FF', '#FB8C00']
                });
            }
        } else {
            renderError();
        }
    }, 1500);
}

function renderArtisan(artisan) {
    document.getElementById('verify-result').innerHTML = `
        <div class="toy-card p-10 border-l-[15px] border-green-500 bg-white shadow-2xl relative overflow-hidden text-left">
            <div class="absolute -top-12 -right-12 w-48 h-48 bg-green-50 rounded-full opacity-60"></div>
            <div class="relative z-10">
                <div class="flex justify-between items-start mb-8">
                    <div>
                        <h3 class="text-3xl font-black text-gray-800 tracking-tight leading-none">${artisan.name}</h3>
                        <p class="text-xl font-bold text-green-600 mt-2 italic">${artisan.nameKannada || ""}</p>
                    </div>
                    <div class="gi-badge">GI CERTIFIED</div>
                </div>

                <div class="grid grid-cols-2 gap-6 mb-10">
                    <div class="p-6 bg-orange-50 rounded-[35px] border-2 border-orange-100 shadow-sm transform -rotate-1 hover:rotate-0 transition-transform">
                        <p class="text-[11px] font-black text-orange-400 uppercase tracking-widest mb-1">Mastery</p>
                        <p class="text-xl font-black text-orange-900">${artisan.experience}</p>
                    </div>
                    <div class="p-6 bg-blue-50 rounded-[35px] border-2 border-blue-100 shadow-sm transform rotate-1 hover:rotate-0 transition-transform">
                        <p class="text-[11px] font-black text-blue-400 uppercase tracking-widest mb-1">Origin</p>
                        <p class="text-xl font-black text-blue-900 truncate">${artisan.village}</p>
                    </div>
                </div>

                <div class="p-8 bg-gradient-to-br from-green-500 to-green-700 rounded-[45px] text-white shadow-2xl flex items-center space-x-6 border-4 border-white/30 shiny-lacquer">
                    <div class="w-20 h-20 lathe-circle bg-white text-green-600 shadow-xl flex-shrink-0">
                        <i class="fas fa-medal text-4xl"></i>
                    </div>
                    <div>
                        <p class="text-xs font-black text-green-100 uppercase tracking-[0.2em]">Verified Masterpiece</p>
                        <p class="text-2xl font-black tracking-tight mt-1 leading-tight">${artisan.toyName}</p>
                    </div>
                </div>
            </div>
        </div>
    `;
}

function renderError() {
    document.getElementById('verify-result').innerHTML = `
        <div class="toy-card p-12 bg-red-50 border-4 border-red-100 text-center shadow-2xl">
            <div class="w-32 h-32 lathe-circle bg-white mx-auto mb-8 shadow-inner border-[10px] border-red-50 relative overflow-hidden">
                <i class="fas fa-ghost text-6xl text-red-500 animate-bounce absolute"></i>
            </div>
            <h3 class="text-3xl font-black text-red-900 leading-none">Fake Alert!</h3>
            <p class="text-sm text-red-600 mt-6 font-bold px-4 leading-relaxed">This ID is NOT registered in our heritage database. Buy original, protect the art!</p>
        </div>
    `;
}

function loadCatalog(category, btn) {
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

    const toys = category === 'all' ? MOCK_DATA.toys : MOCK_DATA.toys.filter(t => t.category === category);

    setTimeout(() => {
        list.innerHTML = '';
        toys.forEach((toy, index) => {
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

function loadMakers() {
    const list = document.getElementById('makers-list');
    list.innerHTML = '';

    MOCK_DATA.workshops.forEach((ws) => {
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
