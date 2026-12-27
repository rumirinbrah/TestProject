package com.jetnsync.testeragp9.network_simulator.presentation.model

import com.jetnsync.testeragp9.R
import com.jetnsync.testeragp9.network_simulator.NetworkProfile

/**
 * Maps a profile to its option card data.
 *
 * The `when` is exhaustive on purpose: a new profile does not compile until it gets UI data.
 *
 * @author zyzz
 */
fun NetworkProfile.toUiModel(): NetworkProfileUiModel {
    val (descriptionRes , iconRes) = when (this) {
        // Placeholder icon for GOOD, shared with DECENT until a dedicated one is added.
        NetworkProfile.GOOD -> R.string.network_profile_good to R.drawable.wifi
        NetworkProfile.DECENT -> R.string.network_profile_decent to R.drawable.wifi
        NetworkProfile.POOR -> R.string.network_profile_poor to R.drawable.network
        NetworkProfile.VERY_POOR -> R.string.network_profile_very_poor to R.drawable.alert
        NetworkProfile.OFFLINE -> R.string.network_profile_offline to R.drawable.airplane
    }
    return NetworkProfileUiModel(
        profile = this ,
        title = name ,
        descriptionRes = descriptionRes ,
        iconRes = iconRes ,
    )
}
