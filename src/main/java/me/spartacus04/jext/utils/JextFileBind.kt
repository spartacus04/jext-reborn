package me.spartacus04.jext.utils

import com.google.gson.annotations.SerializedName
import me.spartacus04.colosseum.ColosseumPlugin
import me.spartacus04.jext.config.ConfigField

/**
 * @suppress
 */
open class JextFileBind(@Transient private val filePath: String, @Transient private val clazz: Class<*>, @Transient private val plugin: ColosseumPlugin) {
    /**
     * Reads the file and binds it to the class.
     */
    fun read() {
        if(!plugin.dataFolder.exists()) plugin.dataFolder.mkdirs()

        val file = plugin.dataFolder.resolve(filePath)

        if(!file.exists()) {
            file.createNewFile()

            save()
        }

        val obj = plugin.gson.fromJson(file.readText(), clazz)

        obj.javaClass.declaredFields.forEach { field ->
            field.isAccessible = true

            field.set(this, field.get(obj))
        }
    }

    /**
     * Reads the file from the specified text and binds it to the class.
     * 
     * @param text The text to read from.
     * 
     * @return Returns true if the text was successfully read, otherwise false.
     */
    fun fromText(text: String) : Boolean {
        try {
            val obj = plugin.gson.fromJson(text, clazz)

            obj.javaClass.declaredFields.forEach { field ->
                field.isAccessible = true

                field.set(this, field.get(obj))
            }

            return true
        } catch (_: Exception) {
            return false
        }
    }

    /**
     * Saves the class to the file.
     */
    fun save() {
        var text = plugin.gson.toJson(this)

        clazz.declaredFields.forEach { field ->
            field.isAccessible = true

            if(!field.isAnnotationPresent(ConfigField::class.java)) return@forEach

            val configField = field.getAnnotation(ConfigField::class.java)
            val serializedName = field.getAnnotation(SerializedName::class.java)?.value ?: field.name
            val propertyPattern = Regex("(?m)^([ \\t]*)\"${Regex.escape(serializedName)}\"[ \\t]*:")
            val match = propertyPattern.find(text) ?: return@forEach
            val indentation = match.groupValues[1]

            text = text.replaceRange(
                match.range,
                "$indentation// ${configField.description} (Default value: ${configField.defaultValue})\n$indentation\"$serializedName\":"
            )
        }

        plugin.dataFolder.resolve(filePath).writeText(text)
    }

    companion object {
        /**
         * Creates a new instance of the specified class and binds it to the file.
         * 
         * @param clazz The class to bind the file to.
         * 
         * @return The instance of the class.
         */
        fun <T : JextFileBind> create(clazz: Class<T>): T {
            val instance = clazz.getDeclaredConstructor().newInstance()

            instance.read()

            return instance
        }
    }
}
