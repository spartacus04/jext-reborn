package me.spartacus04.jext

import com.github.retrooper.packetevents.PacketEvents
import io.github.retrooper.packetevents.factory.spigot.SpigotPacketEventsBuilder
import me.spartacus04.colosseum.ColosseumPlugin
import me.spartacus04.colosseum.utils.main.PluginMain
import me.spartacus04.jext.commands.AdminGuiCommand
import me.spartacus04.jext.commands.DiscCommand
import me.spartacus04.jext.commands.DiscGiveCommand
import me.spartacus04.jext.commands.ExportCommand
import me.spartacus04.jext.commands.FragmentCommand
import me.spartacus04.jext.commands.FragmentGiveCommand
import me.spartacus04.jext.commands.JukeboxGuiCommand
import me.spartacus04.jext.commands.PlayAtCommand
import me.spartacus04.jext.commands.PlayMusicCommand
import me.spartacus04.jext.commands.ReloadCommand
import me.spartacus04.jext.commands.StopMusicCommand
import me.spartacus04.jext.commands.WebUICommand
import me.spartacus04.jext.config.Config
import me.spartacus04.jext.config.ConfigFactory
import me.spartacus04.jext.discs.DiscManager
import me.spartacus04.jext.discs.sources.file.FileSource
import me.spartacus04.jext.discs.sources.nbs.NbsSource
import me.spartacus04.jext.geyser.plugin.GeyserManager
import me.spartacus04.jext.gui.JukeboxGui
import me.spartacus04.jext.integrations.PermissionsIntegrationManager
import me.spartacus04.jext.language.DefaultMessages.DISABLED_MESSAGE
import me.spartacus04.jext.language.DefaultMessages.DOCUMENTATION_LINK
import me.spartacus04.jext.language.DefaultMessages.ENABLED_MESSAGE
import me.spartacus04.jext.language.DefaultMessages.NO_DISCS_FOUND
import me.spartacus04.jext.language.DefaultMessages.UPDATE_LINK
import me.spartacus04.jext.listeners.BlockBrushEvent
import me.spartacus04.jext.listeners.ChestOpenEvent
import me.spartacus04.jext.listeners.CrafterCraftDiscEvent
import me.spartacus04.jext.listeners.CreeperDeathEvent
import me.spartacus04.jext.listeners.DecoratedPotEvent
import me.spartacus04.jext.listeners.DiscUpdateEvent
import me.spartacus04.jext.listeners.InventoryMoveItemEvent
import me.spartacus04.jext.listeners.JukeboxClickEvent
import me.spartacus04.jext.listeners.PlayerJoinEvent
import me.spartacus04.jext.listeners.PrepareCraftingEvent
import me.spartacus04.jext.listeners.RecordPacketEvent
import me.spartacus04.jext.listeners.ResourceStatusEvent
import me.spartacus04.jext.listeners.TrialSpawnerDispenseEvent
import me.spartacus04.jext.listeners.VaultDispenseEvent
import me.spartacus04.jext.utils.BaseUrl
import me.spartacus04.jext.utils.generateSecurePassword
import me.spartacus04.jext.webapi.JextWebServer
import org.bukkit.Bukkit

/**
 * The class `Jext` is the main class of the plugin. It extends the `JavaPlugin` class, which is the main class of all
 * Bukkit plugins.
 *
 * @constructor Creates a new Jext plugin.
 */
@Suppress("unused")
class Jext : ColosseumPlugin() {
    override fun onLoad() {
        PacketEvents.setAPI(SpigotPacketEventsBuilder.build(this))
        PacketEvents.getAPI().load()
    }

    override fun onEnable() {
        try {
            load()
        } catch (e: Exception) {
            e.printStackTrace()
            server.pluginManager.disablePlugin(this)
        }
    }

    override fun onDisable() {
        webServer.stop()
        colosseumLogger.warn(DISABLED_MESSAGE)
    }

    override val i18n = i18nBuilder {
        this.loadInternalLanguageDirectory("langs")
        this.loadExternalLanguageFiles(dataFolder.resolve("langs.json"), "custom", "en_us")
        this.setDefaultLocale("en_us")
        this.setLanguagesToLower(true)
    }

    private fun load() {
        INSTANCE = this
        config = ConfigFactory.createConfigObject(this)

        if(config.WEB_INTERFACE_PASSWORD.isBlank()) {
            val generatedPassword = generateSecurePassword()

            config.WEB_INTERFACE_PASSWORD = generatedPassword
            config.save()

            colosseumLogger.warn("The web interface password was not set: a random one has been generated and saved to the config. It is: $generatedPassword")
        }

        webServer = JextWebServer(this)
        geyserManager = GeyserManager(this)

        discs.registerDiscSource(FileSource(), NbsSource()) {
            integrations.reloadDefaultIntegrations()
            JukeboxGui.loadFromFile()

            colosseumLogger.debug("Finished loading discs from disc sources, found ${discs.count()} discs in total.")

            if(discs.size() == 0) {
                colosseumLogger.warn(NO_DISCS_FOUND)
                colosseumLogger.url(DOCUMENTATION_LINK)
            }
        }

        registerListeners(
            RecordPacketEvent::class.java,
            ChestOpenEvent::class.java,
            CreeperDeathEvent::class.java,
            DiscUpdateEvent::class.java,
            JukeboxClickEvent::class.java,
            PlayerJoinEvent::class.java,
            ResourceStatusEvent::class.java,
            PrepareCraftingEvent::class.java,
            InventoryMoveItemEvent::class.java,
            BlockBrushEvent::class.java,
            DecoratedPotEvent::class.java,
            CrafterCraftDiscEvent::class.java,
            VaultDispenseEvent::class.java,
            TrialSpawnerDispenseEvent::class.java,
        )

        registerCommands {
            addCommands(
                AdminGuiCommand::class.java,
                DiscCommand::class.java,
                DiscGiveCommand::class.java,
                ExportCommand::class.java,
                FragmentCommand::class.java,
                FragmentGiveCommand::class.java,
                JukeboxGuiCommand::class.java,
                PlayAtCommand::class.java,
                PlayMusicCommand::class.java,
                ReloadCommand::class.java,
                StopMusicCommand::class.java,
                WebUICommand::class.java,
            )

            registerMainCommand("jext")
        }

        colosseumLogger.confirm(ENABLED_MESSAGE)

        if(config.CHECK_FOR_UPDATES) {
            checkForUpdates("spartacus04/jext-reborn") {
                if(it != description.version) {
                    colosseumLogger.confirmI18n(this, "update-available")
                    colosseumLogger.url(UPDATE_LINK)
                }
            }
        }
    }

    lateinit var config: Config

    internal val baseUrl = BaseUrl(this)

    val assetsManager = AssetsManager(this)

    val discs = DiscManager(this)

    val integrations = PermissionsIntegrationManager()

    internal lateinit var webServer: JextWebServer

    internal lateinit var geyserManager: GeyserManager
    
    val mainclass = PluginMain::class.java

    companion object {
        lateinit var INSTANCE: Jext
    }
}