package com.jacqulin.gainly.core.network.dto.profile

import com.google.gson.annotations.SerializedName
import com.jacqulin.gainly.core.model.UserProfile
import kotlinx.serialization.Serializable

@Serializable
internal data class UserProfileDto(
    @SerializedName("nickname")
    val nickname: String,
    @SerializedName("email")
    val email: String,
    @SerializedName("tgUsername")
    val tgUsername: String?,
    @SerializedName("registrationDate")
    val registrationDate: String
)

internal fun UserProfileDto.toDomain(): UserProfile {
    return UserProfile(
        nickname = nickname,
        email = email,
        tgUsername = tgUsername,
        registrationDate = registrationDate
    )
}
