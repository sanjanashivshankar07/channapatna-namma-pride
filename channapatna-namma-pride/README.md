# 🪵 Channapatna-Namma Pride
### Authenticity · Heritage · Pride | ನಮ್ಮ ಹೆಮ್ಮೆ

An Android app that uses Gen AI-powered storytelling to protect and promote
**Channapatna wooden toys** — a UNESCO-recognised craft with a Geographical Indication (GI) tag.

---

## 📱 Features

| Screen | Description |
|--------|-------------|
| 🔍 **Verify My Toy** | Enter a 6-digit ID to see the artisan's profile and confirm GI authenticity |
| 🪵 **How It's Made** | Step-by-step Lac & Lathe process with video playback |
| 📍 **Meet the Maker** | Google Maps with 5+ verified workshop pins |
| 🛍 **Toy Catalog** | Browse designs with category filters (Animals, Vehicles, Puzzles, Dolls) |

---

## 🚀 Setup

### 1. Clone the Repo
```bash
git clone https://github.com/YOUR_USERNAME/channapatna-namma-pride.git
cd channapatna-namma-pride
```

### 2. Firebase Setup
1. Go to [Firebase Console](https://console.firebase.google.com) → **New Project** → `channapatna-namma`
2. Add Android App → Package: `com.channapatna.namma`
3. Download `google-services.json` → place it in `app/`
4. Enable **Realtime Database** and **Storage**
5. Import database rules from `firebase_database.rules.json`

### 3. Seed Mock Data
In a debug build, call once from MainActivity:
```kotlin
FirebaseRepository.seedMockData()
```
This populates the 5 artisan profiles with toy IDs: `108423`, `209871`, `334590`, `415267`, `567834`

### 4. Google Maps
Replace `YOUR_GOOGLE_MAPS_API_KEY` in `AndroidManifest.xml` with your Maps SDK key from
[Google Cloud Console](https://console.cloud.google.com).

### 5. Build & Run
```bash
./gradlew assembleDebug
```

---

## 🏗️ Architecture

```
app/
├── activities/
│   ├── SplashActivity.kt
│   ├── MainActivity.kt          ← Bottom nav host
│   ├── ArtisanDetailActivity.kt
│   └── ToyDetailActivity.kt
├── fragments/
│   ├── VerifyFragment.kt        ← GI verification
│   ├── HowMadeFragment.kt       ← Lac & lathe process + video
│   ├── MeetMakerFragment.kt     ← Google Maps + workshop list
│   └── CatalogFragment.kt       ← Toy grid with category chips
├── adapters/
│   └── Adapters.kt              ← ToyAdapter, WorkshopAdapter
├── models/
│   └── Models.kt                ← Artisan, Toy, Workshop data classes
└── utils/
    └── FirebaseRepository.kt    ← All Firebase Realtime DB calls
```

---

## 🗃️ Firebase Data Structure

```json
{
  "artisans": {
    "108423": { "name": "Raju Shilpi", "village": "...", "experience": "22 years", ... },
    "209871": { "name": "Lakshmi Devi", ... }
  },
  "workshops": {
    "ws1": { "name": "Raju Arts & Crafts", "latitude": 12.6521, "longitude": 77.2064, ... }
  },
  "toys": {
    "toy1": { "name": "Rocking Horse", "category": "animals", "price": 850, ... }
  }
}
```

---

## ✅ Success Criteria

- [x] Verification returns correct Artisan name for valid 6-digit ID
- [x] Meet the Maker map shows 5+ workshop pins
- [x] Full Kannada (`kn`) localisation via `values-kn/strings.xml`
- [x] Vibrant, toy-like UI with warm wood & lac colour palette
- [x] GI Tag badge shown on verified artisan profiles and toys

---

## 🌍 Impact Goals

- **GI Tag Protection** — Tech safeguard for Geographical Indication products
- **Artisan Recognition** — Every toy linked to a named, photographed maker
- **Sustainable Play** — Promotes natural, non-toxic lac-dyed toys over plastic

---

## 📦 Tech Stack

- **Language**: Kotlin
- **Min SDK**: 24 (Android 7.0)
- **Database**: Firebase Realtime Database
- **Storage**: Firebase Storage (artisan images, videos)
- **Maps**: Google Maps SDK for Android
- **Video**: ExoPlayer (Media3)
- **Images**: Glide
- **UI**: Material Design 3 + CardViews
- **Localisation**: Kannada (`values-kn`)

---

*Made with ❤️ to preserve the heritage of Channapatna artisans.*
