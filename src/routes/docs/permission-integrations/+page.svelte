<script lang="ts">
	import DocsArticle from '$lib/components/docs/DocsArticle.svelte';
	import TabbedCodeBlock from '$lib/components/docs/TabbedCodeBlock.svelte';

	let buildSystem = 'Maven';
	let language = 'Java';
</script>

<DocsArticle title="PERMISSION INTEGRATIONS">
	<h2 class="text-4xl mb-4">Permission integrations</h2>

	<p>
		A permission integration is used to determine if a player can use a jukebox or open a jukebox
		GUI at a certain block. JEXT has built-in integrations for WorldGuard and GriefPrevention, and
		other plugins can register their own integration by following these steps.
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

	<p>Now create a class that implements the <code>PermissionIntegration</code> interface:</p>

	<TabbedCodeBlock
		bind:currentTab={language}
		tabs={['Java', 'Kotlin']}
		tabsContents={[
			`import me.spartacus04.jext.integrations.PermissionIntegration;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;

public class MyIntegration implements PermissionIntegration {
    @Override
    public String getId() {
        return "my_integration";
    }

    @Override
    public boolean hasJukeboxGuiAccess(Player player, Block block) {
        // Your implementation here
        return true;
    }

    @Override
    public boolean hasJukeboxAccess(Player player, Block block) {
        // Your implementation here
        return true;
    }
}`,
			`import me.spartacus04.jext.integrations.PermissionIntegration
import org.bukkit.block.Block
import org.bukkit.entity.Player

class MyIntegration : PermissionIntegration {
    override val id = "my_integration"

    override fun hasJukeboxGuiAccess(player: Player, block: Block): Boolean {
        // Your implementation here
        return true
    }

    override fun hasJukeboxAccess(player: Player, block: Block): Boolean {
        // Your implementation here
        return true
    }
}`
		]}
	/>

	<p>
		The <code>id</code> must be unique across all integrations. JEXT requires every registered
		integration to return <code>true</code> before a player is allowed to use a jukebox or open its GUI.
	</p>

	<p>
		Finally, register your integration with the plugin's
		<code>PermissionsIntegrationManager</code> (<code>Jext.getIntegrations()</code> in Java or
		<code>Jext.integrations</code> in Kotlin):
	</p>

	<TabbedCodeBlock
		bind:currentTab={language}
		tabs={['Java', 'Kotlin']}
		tabsContents={[
			`import me.spartacus04.jext.Jext;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class MyPlugin extends JavaPlugin {
    @Override
    public void onEnable() {
        try {
            Jext plug = (Jext) Bukkit.getPluginManager().getPlugin("JukeboxExtendedReborn");
            plug.getIntegrations().registerIntegrations(new MyIntegration());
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
            plug.integrations.registerIntegrations(MyIntegration())
        } catch (e: Exception) {
            // Handle the case where the plugin is not found
        }
    }
}`
		]}
	/>

	<p>Your integration is now registered and will be used by JukeboxExtendedReborn.</p>
</DocsArticle>
