package com.jesus.wuwacompanion.data.remote.dto

import com.google.gson.annotations.SerializedName
import com.jesus.wuwacompanion.model.Resonator
import com.jesus.wuwacompanion.model.Skill

/** JSON de GET /resonators y /resonators/{id}. Los campos pueden faltar, por eso son anulables. */
data class ResonatorDto(
    val id: String,
    val name: String,
    val attribute: String?,
    val weapon: String?,
    val rarity: Int?,
    @SerializedName("class") val resonatorClass: String?,
    val birthday: String?,
    val quote: String?,
    val description: String?,
    val imageUrl: String?,
    val skills: List<SkillDto>?,
    val version: String?,
)

data class SkillDto(
    val name: String?,
    val type: String?,
    val description: String?,
)

fun ResonatorDto.toModel() = Resonator(
    id = id,
    name = name,
    attribute = attribute.orUnknown(),
    weapon = weapon.orUnknown(),
    rarity = rarity ?: 0,
    resonatorClass = resonatorClass.orUnknown(),
    birthday = birthday.orUnknown(),
    quote = quote.orEmpty(),
    description = description.orEmpty(),
    imageUrl = imageUrl,
    skills = skills.orEmpty().map { Skill(it.name.orEmpty(), it.type.orEmpty(), it.description.orEmpty()) },
    version = version.orEmpty(),
)

internal fun String?.orUnknown() = if (isNullOrBlank()) "Unknown" else this
