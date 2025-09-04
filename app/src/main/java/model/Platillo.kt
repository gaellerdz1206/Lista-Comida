package model

import android.health.connect.MedicalResourceId
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes


data class Platillo(
    @StringRes val stringResourceId: Int,
    @DrawableRes val drawableResourceId: Int,
    val precio: String,
    val oferta: String
)
