<script lang="ts">
	import DocsArticle from '$lib/components/docs/DocsArticle.svelte';
</script>

<DocsArticle title="OTHER PLUGIN INFO">
	<h2 class="text-4xl mb-4">WebServer</h2>

	<p>
		If you are using the Webserver or the Resource pack host on a public server, you may need to
		specify the public address of the server. You can do this with the
		<code>override-web-interface-base-url</code> config option, or by setting <code>server-ip</code>
		in <code>server.properties</code>. If neither is set, the plugin uses the local host address (or
		<code>127.0.0.1</code>
		for console commands). The webserver listens on
		<code>web-interface-port</code> (default <code>9871</code>). When setting
		<code>override-web-interface-base-url</code>, include the scheme and port if needed, for example
		<code>https://example.com:9871</code>.
	</p>

	<h2 class="text-4xl mb-4">Resource pack host</h2>

	<p>
		If the <code>enable-resource-pack-host</code> config option is enabled, the plugin serves the
		<code>resource-pack.zip</code> file from <code>plugins/JukeboxExtendedReborn</code> at the
		<code>/resource-pack.zip</code> endpoint. If the file is missing, the plugin logs a warning.
		When <code>web-interface-api-enabled</code> is also enabled, players are sent the resource pack automatically
		on join. Because the plugin reads disc metadata directly from the resource pack, you should provide
		an updated pack there after changing your discs.
	</p>

	<p>
		The <code>/jextexport</code> command copies the currently active resource pack to
		<code>plugins/JukeboxExtendedReborn/exported.zip</code>.
	</p>

	<h2 class="text-4xl mb-4">Asset loading</h2>

	<p>
		The plugin loads <code>jext.json</code> and <code>jext.nbs.json</code> from the active resource
		pack. If <code>enable-resource-pack-host</code> is enabled and a
		<code>resource-pack.zip</code> exists in the plugin folder, that file is used. Otherwise the
		plugin downloads the pack from <code>resource-pack-url</code> when set, or from the
		<code>resource-pack</code> property in <code>server.properties</code>.
	</p>

	<p>
		Downloaded packs are stored in the plugin's <code>caches</code> directory. The cache file is
		named after <code>resource-pack-hash</code> (or <code>resource-pack-sha1</code> in
		<code>server.properties</code> when <code>resource-pack-url</code> is not set). If no hash is
		specified, the pack is stored as <code>current.zip</code> and downloaded again every time the plugin
		reloads.
	</p>

	<h2 class="text-4xl mb-4">Jukebox GUI</h2>

	<p>
		The Jukebox GUI is an optional GUI that appears when players right-click jukeboxes (when
		<code>jukebox-behaviour</code> is set to <code>gui</code>) or run the <code>/jukeboxgui</code>
		command. A player can put discs in the GUI by using the left click, and play or stop the selected
		disc by using the right click. When a jukebox is destroyed all discs in its Jukebox GUI are dropped.
		The discs stored in GUIs are saved in the <code>.savedata</code> file. Players need the
		<code>jext.usejukebox</code> permission to interact with jukeboxes.
	</p>

	<h2 class="text-4xl mb-4">Noteblock API support</h2>

	<p>
		If NoteBlockAPI is found in the server plugins directory, JEXT is able to play <code>.nbs</code>
		files alongside other discs. Put the <code>.nbs</code> files in the
		<code>plugins/JukeboxExtendedReborn/nbs</code> directory. The plugin lowercases file names in
		this folder, so keep the file names lowercase. Each file must be named after the disc's
		<code>disc-namespace</code> with the <code>.nbs</code> extension.
	</p>

	<p>
		Metadata for NBS discs is stored in <code>jext.nbs.json</code> inside the resource pack (and
		copied to the plugin folder when loaded). If an <code>.nbs</code> file has no matching entry,
		the plugin creates one from the embedded NBS title, author, and description metadata and saves
		it to <code>nbs.json</code>. Entries whose <code>.nbs</code> file is missing are removed.
		Resource packs exported by the website also include copies of NBS files under
		<code>assets/jext/</code>, but the plugin itself loads the songs from the plugin's
		<code>nbs</code> folder.
	</p>

	<h2 class="text-4xl mb-4">Geyser support</h2>

	<p>
		Geyser is supported both as a Spigot plugin and as standalone. If you use Geyser-Spigot, install
		it normally and leave <code>geyser-standalone-ip-port</code> empty; the plugin will detect it
		automatically. If you use Geyser as a standalone app, install the JEXT extension (the plugin jar
		includes the extension files) in Geyser's <code>extensions</code> directory and set
		<code>geyser-standalone-ip-port</code>
		to the Geyser server's address and Bedrock listener port (<code>ip:port</code>). The JEXT
		extension then acts as a bridge between Geyser and JEXT.
	</p>

	<p>
		You can generate the Bedrock/Geyser resource pack in the WebUI or desktop app. With the desktop
		app connected to the plugin, the pack can be applied directly to Geyser along with the Java
		pack; you can also upload it through the <code>/discs/applygeyser</code> endpoint. Geyser may need
		to be restarted before it applies the new resource pack.
	</p>
</DocsArticle>
