package com.example.nrtreplacer.data.remote

import com.google.gson.annotations.SerializedName

data class NominatimResponse(
    @SerializedName("display_name") val displayName: String,
    @SerializedName("address") val address: NominatimAddress?
)

data class NominatimAddress(
    val amenity: String?,
    val shop: String?,
    val building: String?,
    val road: String?,
    val house_number: String?,
    val city: String?,
    val town: String?,
    val village: String?,
    val office: String?,
    val leisure: String?,
    val tourism: String?
)

