package com.example.medisecure.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Medicine(
    var id: Long = System.currentTimeMillis(),
    var name: String = "",
    var description: String = "",
    var dosage: String = "",
    var price: Double = 0.0,
    var stock: Int = 0
) : Parcelable
