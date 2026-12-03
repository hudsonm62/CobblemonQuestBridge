package com.ziroau.cobblequestbridge

import com.ziroau.cobblequestbridge.events.BridgeEvents
import com.ziroau.cobblequestbridge.molang.MoLangFunctions
import com.ziroau.cobblequestbridge.rewards.BridgeRewards
import com.ziroau.cobblequestbridge.tasks.BridgeTasks
import org.apache.logging.log4j.LogManager
import org.apache.logging.log4j.Logger

object CobbleQuestBridge {
    const val MOD_ID = "cobblequestbridge"
    val LOGGER: Logger = LogManager.getLogger(MOD_ID)

    fun init() {
        MoLangFunctions.register()
        BridgeTasks.register()
        BridgeRewards.register()
        BridgeEvents.register()

        LOGGER.info("Cobblemon Quest Bridge initialized.")
    }
}
