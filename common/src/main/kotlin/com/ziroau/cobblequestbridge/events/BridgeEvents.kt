package com.ziroau.cobblequestbridge.events

import com.ziroau.cobblequestbridge.CobbleQuestBridge.LOGGER

object BridgeEvents {
    fun register() {
        PokemonCatchHandler.register()
        PokemonDefeatHandler.register()
        PokemonEvolutionHandler.register()
        BattleWinHandler.register()
        DexHandler.register()
        PokemonTradeHandler.register()
        FossilRestoreHandler.register()

        LOGGER.debug("CQB Event Handlers registered.")
    }
}
