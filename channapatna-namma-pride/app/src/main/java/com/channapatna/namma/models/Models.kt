package com.channapatna.namma.models

data class Artisan(
    val id: String = "",
    val name: String = "",
    val nameKannada: String = "",
    val village: String = "",
    val experience: String = "",
    val toysMade: String = "",
    val woodType: String = "",
    val profileImageUrl: String = "",
    val videoUrl: String = "",
    val isGiCertified: Boolean = true,
    val toyName: String = "",
    val workshopId: String = ""
)

data class Toy(
    val id: String = "",
    val name: String = "",
    val nameKannada: String = "",
    val price: Int = 0,
    val category: String = "",
    val description: String = "",
    val imageUrl: String = "",
    val artisanId: String = "",
    val woodType: String = "",
    val lacColors: List<String> = emptyList(),
    val isGiTagged: Boolean = true,
    val isAvailable: Boolean = true
)

data class Workshop(
    val id: String = "",
    val name: String = "",
    val nameKannada: String = "",
    val address: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val phone: String = "",
    val timings: String = "",
    val rating: Float = 0f,
    val isGiCertified: Boolean = true,
    val badge: String = "",
    val imageUrl: String = ""
)

data class VerificationResult(
    val isValid: Boolean,
    val artisan: Artisan? = null,
    val errorMessage: String = ""
)
