<script lang="ts">
	import DocsArticle from '$lib/components/docs/DocsArticle.svelte';
	import TabbedCodeBlock from '$lib/components/docs/TabbedCodeBlock.svelte';

	let buildSystem = 'Maven';
	let language = 'Java';
</script>

<DocsArticle title="CUSTOM DISC SOURCES">
	<h2 class="text-4xl mb-4">Custom disc sources</h2>

	<p>
		Custom disc sources are used to add custom music discs to the plugin. A plugin can register its
		own disc source by following these steps.
	</p>

	<p>First add the jext repository and dependency:</p>

	<TabbedCodeBlock
		bind:currentTab={buildSystem}
		tabs={['Maven', 'Gradle Groovy', 'Gradle Kotlin']}
		tabsContents={[
			`<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>

<!-- ... -->

<dependency>
    <groupId>com.github.spartacus04</groupId>
    <artifactId>jext-reborn</artifactId>
    <version>VERSION</version>
    <scope>provided</scope>
    <exclusions>
        <exclusion>
            <groupId>*</groupId>
            <artifactId>*</artifactId>
        </exclusion>
    </exclusions>
</dependency>`,
			`dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        mavenCentral()
        maven { url 'https://jitpack.io' }
    }
}

// ...

dependencies {
    compileOnly 'com.github.spartacus04:jext-reborn:VERSION'
}`,
			`repositories {
    mavenCentral()
    maven { url = uri('https://jitpack.io') }
}

// ...

dependencies {
    compileOnly("com.github.spartacus04:jext-reborn:VERSION")
}`
		]}
	/>

	<p>
		Now create a class that implements the <code>DiscPlayingMethod</code> interface, to define how you
		want to play the discs.
	</p>

	<TabbedCodeBlock
		bind:currentTab={language}
		tabs={['Java', 'Kotlin']}
		tabsContents={[
			`import me.spartacus04.jext.discs.discplaying.DiscPlayingMethod;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public class MyDiscPlayingMethod implements DiscPlayingMethod {
    // Plays the disc at the specified location.
    @Override
    public void playLocation(Location location, String namespace, float volume, float pitch) {
        // Your implementation here
    }

    // Plays the disc for the specified player.
    @Override
    public void playPlayer(Player player, String namespace, float volume, float pitch) {
        // Your implementation here
    }
}`,
			`import me.spartacus04.jext.discs.discplaying.DiscPlayingMethod
import org.bukkit.Location
import org.bukkit.entity.Player

class MyDiscPlayingMethod : DiscPlayingMethod {
    // Plays the disc at the specified location.
    override fun playLocation(location: Location, namespace: String, volume: Float, pitch: Float) {
        // Your implementation here
    }

    // Plays the disc for the specified player.
    override fun playPlayer(player: Player, namespace: String, volume: Float, pitch: Float) {
        // Your implementation here
    }
}`
		]}
	/>

	<p>
		Now create a class that implements the <code>DiscSource</code> interface, to define how you want
		to load the discs. <code>getDiscs</code> is a Kotlin suspend function, so Java implementations
		must include the <code>Continuation</code> parameter and return
		<code>Object</code>.
	</p>

	<TabbedCodeBlock
		bind:currentTab={language}
		tabs={['Java', 'Kotlin']}
		tabsContents={[
			`import kotlin.coroutines.Continuation;
import me.spartacus04.jext.Jext;
import me.spartacus04.jext.discs.sources.DiscSource;
import me.spartacus04.jext.discs.Disc;

import java.util.List;

public class MyDiscSource implements DiscSource {
    // Gets the discs.
    @Override
    public Object getDiscs(Jext plugin, Continuation<? super List<Disc>> continuation) {
        // Your implementation here
        return List.of();
    }
}`,
			`import me.spartacus04.jext.Jext
import me.spartacus04.jext.discs.sources.DiscSource
import me.spartacus04.jext.discs.Disc

class MyDiscSource : DiscSource {
    // Gets the discs.
    override suspend fun getDiscs(plugin: Jext): List<Disc> {
        // Your implementation here
        return emptyList()
    }
}`
		]}
	/>

	<p>
		Before playing the discs, you need to register a method to stop the discs' playback. To do this,
		create a class that implements the <code>DiscStoppingMethod</code> interface.
	</p>

	<TabbedCodeBlock
		bind:currentTab={language}
		tabs={['Java', 'Kotlin']}
		tabsContents={[
			`import me.spartacus04.jext.discs.discstopping.DiscStoppingMethod;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.List;

public class MyDiscStoppingMethod implements DiscStoppingMethod {
    // Defines the list of required plugins for the disc stopping method.
    @Override
    public List<String> requires() {
        return List.of();
    }

    // Stops the disc for the specified player.
    @Override
    public void stop(Player player) {
        // Your implementation here
    }

    // Stops the disc for the specified player with the specified namespace.
    @Override
    public void stop(Player player, String namespace) {
        // Your implementation here
    }

    // Stops the disc for the specified location.
    @Override
    public void stop(Location location) {
        // Your implementation here
    }

    // Stops the disc for the specified location with the specified namespace.
    @Override
    public void stop(Location location, String namespace) {
        // Your implementation here
    }
}`,
			`import me.spartacus04.jext.discs.discstopping.DiscStoppingMethod
import org.bukkit.Location
import org.bukkit.entity.Player

class MyDiscStoppingMethod : DiscStoppingMethod {
    // Defines the list of required plugins for the disc stopping method.
    override val requires = emptyList<String>()

    // Stops the disc for the specified player.
    override fun stop(player: Player) {
        // Your implementation here
    }

    // Stops the disc for the specified player with the specified namespace.
    override fun stop(player: Player, namespace: String) {
        // Your implementation here
    }

    // Stops the disc for the specified location.
    override fun stop(location: Location) {
        // Your implementation here
    }

    // Stops the disc for the specified location with the specified namespace.
    override fun stop(location: Location, namespace: String) {
        // Your implementation here
    }
}`
		]}
	/>

	<p>
		Finally, register the custom disc source and disc stopping method using the plugin's
		<code>DiscManager</code> (<code>Jext.getDiscs()</code> in Java or <code>Jext.discs</code> in Kotlin).
		Registering a disc source also triggers an asynchronous reload of the discs; the optional callback
		runs after the reload finishes.
	</p>

	<TabbedCodeBlock
		bind:currentTab={language}
		tabs={['Java', 'Kotlin']}
		tabsContents={[
			`import me.spartacus04.jext.Jext;
import me.spartacus04.jext.discs.sources.DiscSource;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class MyPlugin extends JavaPlugin {
    @Override
    public void onEnable() {
        try {
            Jext plug = (Jext) Bukkit.getPluginManager().getPlugin("JukeboxExtendedReborn");
            plug.getDiscs().registerDiscSource(
                new DiscSource[] { new MyDiscSource() },
                null
            );
            plug.getDiscs().registerDiscStoppingMethod(new MyDiscStoppingMethod());
        } catch (Exception e) {
            // Handle the case where the plugin is not found
        }
    }
}`,
			`import me.spartacus04.jext.Jext
import org.bukkit.Bukkit
import org.bukkit.plugin.java.JavaPlugin

class MyPlugin : JavaPlugin() {
    override fun onEnable() {
        try {
            val plug = Bukkit.getPluginManager().getPlugin("JukeboxExtendedReborn") as Jext
            plug.discs.registerDiscSource(MyDiscSource()) { println("Discs reloaded") }
            plug.discs.registerDiscStoppingMethod(MyDiscStoppingMethod())
        } catch (e: Exception) {
            // Handle the case where the plugin is not found
        }
    }
}`
		]}
	/>

	<p>You can now use the discs in game!</p>
</DocsArticle>
