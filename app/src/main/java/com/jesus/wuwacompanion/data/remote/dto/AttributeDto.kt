package com.jesus.wuwacompanion.data.remote.dto

import com.jesus.wuwacompanion.model.Attribute

/** JSON de GET /attributes. */
data class AttributeDto(
    val id: String,
    val name: String,
    val description: String?,
    val color: String?,
    val imageUrl: String?,
)

fun AttributeDto.toModel() = Attribute(id, name, description.orEmpty(), color, imageUrl)
