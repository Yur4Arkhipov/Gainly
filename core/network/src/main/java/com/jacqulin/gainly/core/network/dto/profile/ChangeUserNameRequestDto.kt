package com.jacqulin.gainly.core.network.dto.profile

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class ChangeUserNameRequestDto(
    @SerializedName("newUsername")
    val newUsername: String
)