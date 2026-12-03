package com.ziroau.cobblequestbridge.api.client.settings.base

import com.cobblemon.mod.common.api.pokedex.Dexes
import com.ziroau.iolaus.api.client.settings.base.BaseAutocompleteSetting

/**
 * Provides a [BaseAutocompleteSetting] Setting for Pokédex Regions
 */
class PokedexAutocompleteSetting : BaseAutocompleteSetting(false) {
    override val defaultValue: String = "global"
    override val suggestions: List<String> = Dexes.dexEntryMap.keys.map { it.toString() } + listOf("global")
    companion object {
        @JvmField
        val INSTANCE = PokedexAutocompleteSetting()
    }
}
