package com.example.retrofityroom.data.local.entity

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class Converters {
    private val gson = Gson()

    @TypeConverter
    fun fromStringList(value: String?): List<String> =
        value?.let { gson.fromJson(it, Array<String>::class.java).toList() } ?: emptyList()

    @TypeConverter
    fun toStringList(list: List<String>): String = gson.toJson(list)

    @TypeConverter
    fun fromStringIntMap(value: String?): Map<String, Int> =
        value?.let {
            val type = object : TypeToken<Map<String, Int>>() {}.type
            gson.fromJson(it, type)
        } ?: emptyMap()

    @TypeConverter
    fun toStringIntMap(map: Map<String, Int>): String = gson.toJson(map)
}
