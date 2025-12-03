package com.refood.app.data.remote.request

import com.google.gson.annotations.SerializedName

data class FavoriteRequest(
    @SerializedName("restaurant_id")
    val restaurantId: Int
)
