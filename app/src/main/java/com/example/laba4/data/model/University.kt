package com.example.laba4.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "universities")
data class University(
    @PrimaryKey
    val name: String,
    @SerializedName("alpha_two_code")
    val alphaTwoCode: String,
    val country: String,
    @SerializedName("state-province")
    val stateProvince: String?,
    val domains: List<String>,
    @SerializedName("web_pages")
    val webPages: List<String>
)

