package com.channapatna.namma.utils

import com.channapatna.namma.models.Artisan
import com.channapatna.namma.models.Toy
import com.channapatna.namma.models.VerificationResult
import com.channapatna.namma.models.Workshop
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.tasks.await

object FirebaseRepository {

    private val db = FirebaseDatabase.getInstance()
    private val artisansRef = db.getReference("artisans")
    private val toysRef = db.getReference("toys")
    private val workshopsRef = db.getReference("workshops")

    /**
     * Verify a toy by its 6-digit unique ID.
     * Returns the artisan profile if found, or an error result.
     */
    suspend fun verifyToy(toyId: String): VerificationResult {
        return try {
            val snapshot = artisansRef
                .orderByChild("toyId")
                .equalTo(toyId)
                .get()
                .await()

            if (snapshot.exists()) {
                val artisan = snapshot.children.first()
                    .getValue(Artisan::class.java)
                VerificationResult(isValid = true, artisan = artisan)
            } else {
                VerificationResult(
                    isValid = false,
                    errorMessage = "Invalid ID. This toy cannot be verified. Beware of counterfeits!"
                )
            }
        } catch (e: Exception) {
            VerificationResult(
                isValid = false,
                errorMessage = "Network error. Please check your connection."
            )
        }
    }

    /**
     * Fetch all artisan profiles for the directory.
     */
    suspend fun getAllArtisans(): List<Artisan> {
        return try {
            val snapshot = artisansRef.get().await()
            snapshot.children.mapNotNull { it.getValue(Artisan::class.java) }
        } catch (e: Exception) {
            emptyList()
        }
    }

    /**
     * Fetch all workshops (at least 5 for the map pins).
     */
    suspend fun getAllWorkshops(): List<Workshop> {
        return try {
            val snapshot = workshopsRef.get().await()
            snapshot.children.mapNotNull { it.getValue(Workshop::class.java) }
        } catch (e: Exception) {
            emptyList()
        }
    }

    /**
     * Fetch toys, optionally filtered by category.
     */
    suspend fun getToys(category: String? = null): List<Toy> {
        return try {
            val query = if (category != null && category != "all") {
                toysRef.orderByChild("category").equalTo(category)
            } else {
                toysRef
            }
            val snapshot = query.get().await()
            snapshot.children.mapNotNull { it.getValue(Toy::class.java) }
        } catch (e: Exception) {
            emptyList()
        }
    }

    /**
     * Seed mock data into Firebase for demo/testing purposes.
     * Call this once from a debug build to populate the database.
     */
    fun seedMockData() {
        val artisans = mapOf(
            "108423" to mapOf("id" to "108423", "name" to "Raju Shilpi", "nameKannada" to "ರಾಜು ಶಿಲ್ಪಿ", "village" to "Channapatna Main Bazaar", "experience" to "22 years", "toysMade" to "1,240+", "woodType" to "Ivory Wood", "isGiCertified" to true, "toyName" to "Rocking Horse", "toyId" to "108423"),
            "209871" to mapOf("id" to "209871", "name" to "Lakshmi Devi", "nameKannada" to "ಲಕ್ಷ್ಮೀ ದೇವಿ", "village" to "Ramanagara Road Workshop", "experience" to "18 years", "toysMade" to "980+", "woodType" to "Hale Mara", "isGiCertified" to true, "toyName" to "Nesting Dolls", "toyId" to "209871"),
            "334590" to mapOf("id" to "334590", "name" to "Govinda Rao", "nameKannada" to "ಗೋವಿಂದ ರಾವ್", "village" to "Old Town Artisan Colony", "experience" to "31 years", "toysMade" to "3,100+", "woodType" to "Ivory Wood", "isGiCertified" to true, "toyName" to "Animal Puzzle", "toyId" to "334590"),
            "415267" to mapOf("id" to "415267", "name" to "Savitha Kumari", "nameKannada" to "ಸವಿತಾ ಕುಮಾರಿ", "village" to "Bidadi Heritage Cluster", "experience" to "14 years", "toysMade" to "670+", "woodType" to "Hale Mara", "isGiCertified" to true, "toyName" to "Spinning Top", "toyId" to "415267"),
            "567834" to mapOf("id" to "567834", "name" to "Manjunath S.", "nameKannada" to "ಮಂಜುನಾಥ್ ಎಸ್.", "village" to "Channapatna Craft Hub", "experience" to "26 years", "toysMade" to "2,200+", "woodType" to "Ivory Wood", "isGiCertified" to true, "toyName" to "Elephant Family", "toyId" to "567834")
        )
        artisans.forEach { (key, value) -> artisansRef.child(key).setValue(value) }

        val workshops = listOf(
            mapOf("id" to "ws1", "name" to "Raju Arts & Crafts", "address" to "14, Bazaar St, Channapatna", "latitude" to 12.6521, "longitude" to 77.2064, "timings" to "9am–6pm", "rating" to 4.9, "badge" to "GI Certified · Est. 1987"),
            mapOf("id" to "ws2", "name" to "Lakshmi Workshop", "address" to "32, Ramanagara Rd", "latitude" to 12.6545, "longitude" to 77.2101, "timings" to "8am–7pm", "rating" to 4.8, "badge" to "Award Winner 2023"),
            mapOf("id" to "ws3", "name" to "Shilpi Crafts Heritage", "address" to "Old Town, Near Temple Sq.", "latitude" to 12.6498, "longitude" to 77.2033, "timings" to "10am–5pm", "rating" to 5.0, "badge" to "National Craft Awardee"),
            mapOf("id" to "ws4", "name" to "Namma Toys Co-op", "address" to "Industrial Area, Unit 7", "latitude" to 12.6560, "longitude" to 77.2155, "timings" to "9am–8pm", "rating" to 4.7, "badge" to "GI Certified Co-op"),
            mapOf("id" to "ws5", "name" to "Heritage Wood Works", "address" to "Craft Village Rd", "latitude" to 12.6480, "longitude" to 77.1998, "timings" to "9am–6pm", "rating" to 4.9, "badge" to "Sustainable Craft Award")
        )
        workshops.forEachIndexed { i, ws -> workshopsRef.child("ws${i+1}").setValue(ws) }
    }
}
