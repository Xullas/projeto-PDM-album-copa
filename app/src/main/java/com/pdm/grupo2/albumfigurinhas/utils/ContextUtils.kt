package com.pdm.grupo2.albumfigurinhas.utils

import android.annotation.SuppressLint
import android.content.Context

@SuppressLint("DiscouragedApi")
fun Context.getDrawableId(name: String?): Int {
    if (name.isNullOrEmpty()) return 0
    return resources.getIdentifier(name, "drawable", packageName)
}