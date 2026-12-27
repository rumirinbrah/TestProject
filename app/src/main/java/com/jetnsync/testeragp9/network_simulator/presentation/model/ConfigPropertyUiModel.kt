package com.jetnsync.testeragp9.network_simulator.presentation.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.runtime.Immutable

/**
 * One value of the selected configuration, shown as a card.
 *
 * @property labelRes Name of the property.
 * @property value Formatted value without its unit.
 * @property unitRes Unit shown after the value, or `null` when the value carries its own.
 * @property isHighlighted Draws the value in the accent color.
 * @property iconRes Icon shown before the label. `null` until property icons are added.
 *
 * @author zyzz
 */
@Immutable
data class ConfigPropertyUiModel(
    @StringRes val labelRes: Int ,
    val value: String ,
    @StringRes val unitRes: Int? = null ,
    val isHighlighted: Boolean = true ,
    @DrawableRes val iconRes: Int? = null ,
)
