package com.ziroau.cobblequestbridge.client.tasks.widgets

import com.cobblemon.mod.common.api.events.pokemon.PokedexDataChangedEvent
import com.ziroau.cobblequestbridge.api.client.widgets.PokemonIconRenderer
import com.ziroau.cobblequestbridge.tasks.PokedexProgressTask
import com.ziroau.iolaus.api.client.widgets.AbstractProgressTaskWidget
import earth.terrarium.heracles.api.quests.QuestIcon
import earth.terrarium.heracles.common.handlers.progress.TaskProgress
import net.minecraft.nbt.AbstractNbtNumber
import net.minecraft.text.Text

class PokedexProgressTaskWidget(
    override val task: PokedexProgressTask,
    override val progress: TaskProgress<AbstractNbtNumber>
) : AbstractProgressTaskWidget<PokedexDataChangedEvent, AbstractNbtNumber, PokedexProgressTask>() {
    private val dexIdentifier = task.parseDexIdentifier()

    override val widgetItemIcon: QuestIcon<*>
        get() = task.icon()

    override val iconRenderer = PokemonIconRenderer.preferred(task.pokemonIcon())

    private fun getDexName(): Text {
        if (dexIdentifier == null)
            return Text.translatable("widget.cobblequestbridge.pokedex_progress.dex.global")

        return Text.translatable("cobblemon.ui.pokedex.region.${dexIdentifier.path}")
    }

    private fun getTitleText(): Text {
        val isGlobal = dexIdentifier == null

        val translationKey = "tasks.cobblequestbridge.pokedex_progress.title.seen" +
                if (task.caughtOnly) ".caught" else ""

        return if (isGlobal)
            // we don't need to display a dex name in the title here
            Text.translatable("$translationKey.global", task.amount)
        else
            Text.translatable(translationKey, task.amount, getDexName())
    }

    private fun getDescriptionText(): Text {
        val translationKey = "tasks.cobblequestbridge.pokedex_progress.description.seen" +
                if (task.caughtOnly) ".caught" else ""

        return Text.translatable(translationKey, task.amount, getDexName())
    }

    override val widgetTitle: Text
        get() = task.titleOr(getTitleText())
    override val widgetDescription: Text
        get() = task.descriptionOr(getDescriptionText())
}
