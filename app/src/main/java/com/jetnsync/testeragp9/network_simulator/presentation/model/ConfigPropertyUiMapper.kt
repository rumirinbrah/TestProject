package com.jetnsync.testeragp9.network_simulator.presentation.model

import com.jetnsync.testeragp9.R
import com.jetnsync.testeragp9.network_simulator.NetworkSimulationConfig
import java.util.Locale

private const val MILLIS_PER_SECOND = 1_000L
private const val PERCENT = 100

/**
 * Maps a configuration to the property cards, in display order.
 *
 * The online and offline cards are left out when the configuration does not define them.
 *
 * @author zyzz
 */
fun NetworkSimulationConfig.toPropertyUiModels(): List<ConfigPropertyUiModel> = listOfNotNull(
    ConfigPropertyUiModel(
        labelRes = R.string.network_property_latency ,
        value = latencyMs.toString() ,
        unitRes = R.string.network_unit_ms ,
    ) ,
    ConfigPropertyUiModel(
        labelRes = R.string.network_property_jitter ,
        value = jitterMs.toString() ,
        unitRes = R.string.network_unit_ms ,
    ) ,
    ConfigPropertyUiModel(
        labelRes = R.string.network_property_failure_rate ,
        value = failureRate.toPercentText() ,
    ) ,
    ConfigPropertyUiModel(
        labelRes = R.string.network_property_midway_failure ,
        value = midwayFailureRate.toPercentText() ,
    ) ,
    onlineTimeMs?.let {
        ConfigPropertyUiModel(
            labelRes = R.string.network_property_online_time ,
            value = it.toSecondsText() ,
            unitRes = R.string.network_unit_sec ,
            isHighlighted = false ,
        )
    } ,
    offlineTimeMs?.let {
        ConfigPropertyUiModel(
            labelRes = R.string.network_property_offline_time ,
            value = it.toSecondsText() ,
            unitRes = R.string.network_unit_sec ,
            isHighlighted = false ,
        )
    } ,
)

// Formatted to one decimal because float math yields values such as 30.000002.
private fun Float.toPercentText(): String = String.format(Locale.US , "%.1f%%" , this * PERCENT)

private fun LongRange.toSecondsText(): String =
    "${first / MILLIS_PER_SECOND}-${last / MILLIS_PER_SECOND}"
