# Keep all class and member names readable (instead of -dontobfuscate,
# which also prevents ProGuard from stripping debug attributes).
-keepnames class ** {
    *;
}

# The plugin entry point is loaded by Bukkit from plugin.yml.
-keep class me.spartacus04.jext.Jext {
    *;
}
-keep class me.spartacus04.jext.Jext$* {
    *;
}

# The Geyser extension entry point is loaded from extension.yml.
-keep class me.spartacus04.jext.geyser.** {
    *;
}

# Commands are instantiated reflectively by Colosseum.
-keep class me.spartacus04.jext.commands.** {
    *;
}

# Config is serialized by Gson and inspected through ConfigField/SerializedName annotations.
-keep class me.spartacus04.jext.config.** {
    *;
}

# Event handlers are discovered through the @EventHandler annotation.
-keep class me.spartacus04.jext.listeners.** {
    *;
}
-keepclassmembers class * {
    @org.bukkit.event.EventHandler <methods>;
}

# Relocated libraries (Gson, Colosseum, Kotlin stdlib, bStats, NBTEditor) use reflection internally.
-keep class me.spartacus04.jext.dependencies.** {
    *;
}

# Optional Paper/Folia APIs referenced by Colosseum and bStats, absent from the Spigot API.
-dontwarn net.minecraft.**
-dontwarn io.papermc.paper.**
-dontwarn me.spartacus04.jext.dependencies.colosseum.**
-dontwarn me.spartacus04.jext.dependencies.errorprone.**
-dontwarn org.codehaus.mojo.animal_sniffer.**

# Gson uses annotations and generic signatures at runtime.
-keepattributes Signature,InnerClasses,EnclosingMethod
-keepattributes *Annotation*

# Gson discovers fields reflectively, so keep serialized model classes and their fields.
-keep class me.spartacus04.jext.gui.JukeboxEntry {
    *;
}
-keep class me.spartacus04.jext.discs.sources.file.FileDisc {
    *;
}
-keep class me.spartacus04.jext.discs.sources.nbs.NbsDisc {
    *;
}
-keepclassmembers class * {
    @me.spartacus04.jext.dependencies.gson.annotations.SerializedName <fields>;
}
