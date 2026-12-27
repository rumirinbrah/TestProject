package com.jetnsync.testeragp9.network_simulator.presentation.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.runtime.Immutable
import com.jetnsync.testeragp9.network_simulator.NetworkProfile

/**
 * Presentation data of a [NetworkProfile], kept apart so the enum stays free of UI resources.
 *
 * @property profile Profile reported back when this option is picked.
 * @property title Name shown on the option card.
 * @property descriptionRes Short summary of the simulated conditions.
 * @property iconRes Drawable shown in the card's leading slot, drawn with its own colors.
 *
 * @author zyzz
 */
@Immutable
data class NetworkProfileUiModel(
    val profile: NetworkProfile ,
    val title: String ,
    @StringRes val descriptionRes: Int ,
    @DrawableRes val iconRes: Int ,
)
