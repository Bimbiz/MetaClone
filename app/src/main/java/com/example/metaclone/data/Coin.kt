package com.example.metaclone.data

import com.google.gson.annotations.SerializedName

enum class AssetType {
    CRYPTO, STABLECOIN, FIAT
}

data class Coin(
    @SerializedName("id") val id: String,
    @SerializedName("symbol") val symbol: String,
    @SerializedName("name") val name: String,
    @SerializedName("current_price") val currentPrice: Double,
    @SerializedName("image") val image: String,
    @SerializedName("price_change_percentage_24h") val priceChange24h: Double,
    val type: AssetType = AssetType.CRYPTO
)