package com.my.domain.models

data class Pokemon(
    val id: Int,
    val name: String,
    val color: String,
    val hp: Int,
    val attack: Int,
    val defence: Int,
    val typeList: List<String>,
)
