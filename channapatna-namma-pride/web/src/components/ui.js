export function renderArtisan(artisan) {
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

export function renderError() {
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
