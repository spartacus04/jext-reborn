<script lang="ts">
	import DocsArticle from '$lib/components/docs/DocsArticle.svelte';
	import { base } from '$app/paths';
	import { flame } from '$lib/assets';
	import hljs from 'highlight.js/lib/core';
	import json from 'highlight.js/lib/languages/json';
	import { onMount } from 'svelte';

	hljs.registerLanguage('json', json);
	hljs.highlightAll();
	onMount(() => {
		hljs.highlightAll();
	});
</script>

<DocsArticle title="CONFIGURATION">
	<h2 class="text-4xl mb-4">Configuring the plugin</h2>

	<p>
		The plugin generates a commented default configuration file at
		<code>plugins/JukeboxExtendedReborn/config.json</code>. You can edit it with any text editor, or
		change it through the WebUI or desktop app.
	</p>

	<div class="docs-callout docs-callout-tip">
		<img src={flame} alt="" />
		<div>
			You can also use the desktop app to configure the plugin. Check out the
			<a href="{base}/docs/desktop-app">desktop app documentation</a> for more information.
		</div>
	</div>

	<h2 class="text-4xl my-4">Config nodes</h2>

	<p>Here is a quick overview of all configuration nodes and their defaults.</p>

	<div class="docs-table-wrap">
		<table>
			<thead>
				<tr>
					<th>Node</th>
					<th>Default</th>
					<th>Description</th>
				</tr>
			</thead>
			<tbody>
				<tr>
					<td><code>lang</code></td>
					<td><code>"auto"</code></td>
					<td
						>Language mode: <code>auto</code>, <code>custom</code>, <code>silent</code>, or a locale
						code.</td
					>
				</tr>
				<tr>
					<td><code>jukebox-behaviour</code></td>
					<td><code>"vanilla"</code></td>
					<td>Jukebox interaction behaviour: <code>vanilla</code> or <code>gui</code>.</td>
				</tr>
				<tr>
					<td><code>jukebox-gui-style</code></td>
					<td><code>"scroll-vertical"</code></td>
					<td>Layout style of the jukebox GUI.</td>
				</tr>
				<tr>
					<td><code>jukebox-gui-size</code></td>
					<td><code>96</code></td>
					<td>Maximum number of items that can be added to a jukebox GUI.</td>
				</tr>
				<tr>
					<td><code>disable-music-overlap</code></td>
					<td><code>true</code></td>
					<td>Prevents starting music while other music is already playing.</td>
				</tr>
				<tr>
					<td><code>jukebox-range</code></td>
					<td><code>64</code></td>
					<td
						>Sound playback range in blocks. Values of <code>0</code> or less are intended to play for
						everyone.</td
					>
				</tr>
				<tr>
					<td><code>disc-modify-item-name</code></td>
					<td><code>false</code></td>
					<td>Puts the disc title and author in the item name instead of the lore.</td>
				</tr>
				<tr>
					<td><code>disc-loottables-limit</code></td>
					<td><code>&#123;&#125;</code></td>
					<td>Per-loot-table maximum number of discs. Falls back to <code>2</code>.</td>
				</tr>
				<tr>
					<td><code>fragment-loottables-limit</code></td>
					<td><code>&#123;&#125;</code></td>
					<td>Per-loot-table maximum number of disc fragments. Falls back to <code>3</code>.</td>
				</tr>
				<tr>
					<td><code>force-resource-pack</code></td>
					<td><code>false</code></td>
					<td>Forces players to use the resource pack or be kicked.</td>
				</tr>
				<tr>
					<td><code>resource-pack-url</code></td>
					<td><code>""</code></td>
					<td>Optional resource pack URL used by the plugin to read JEXT metadata.</td>
				</tr>
				<tr>
					<td><code>resource-pack-hash</code></td>
					<td><code>""</code></td>
					<td>Hash for <code>resource-pack-url</code>, also used as the cache key.</td>
				</tr>
				<tr>
					<td><code>geyser-standalone-ip-port</code></td>
					<td><code>""</code></td>
					<td>Geyser standalone <code>ip:port</code> for the Geyser integration.</td>
				</tr>
				<tr>
					<td><code>check-for-updates</code></td>
					<td><code>true</code></td>
					<td>Checks for plugin updates on startup.</td>
				</tr>
				<tr>
					<td><code>allow-metrics</code></td>
					<td><code>true</code></td>
					<td>Sends anonymous plugin metrics to bStats.</td>
				</tr>
				<tr>
					<td><code>enable-resource-pack-host</code></td>
					<td><code>true</code></td>
					<td>Hosts <code>resource-pack.zip</code> and sends it to players.</td>
				</tr>
				<tr>
					<td><code>web-interface-port</code></td>
					<td><code>9871</code></td>
					<td>Port used for the Web API and resource pack host.</td>
				</tr>
				<tr>
					<td><code>override-web-interface-base-url</code></td>
					<td><code>""</code></td>
					<td>Custom public base URL for the Web API and resource pack host.</td>
				</tr>
				<tr>
					<td><code>web-interface-api-enabled</code></td>
					<td><code>true</code></td>
					<td>Enables the Web API used to edit discs and configuration remotely.</td>
				</tr>
				<tr>
					<td><code>web-interface-password</code></td>
					<td><code>""</code></td>
					<td>Password for the Web API. If blank, a random password is generated on startup.</td>
				</tr>
			</tbody>
		</table>
	</div>

	<h2 class="text-4xl my-4">Configuration values</h2>

	<p>Here is a list of all the possible values that you can use to configure the plugin:</p>

	<h3 class="text-2xl my-4">Language mode</h3>

	<p>The language mode of the plugin. You can use the following values:</p>

	<ul class="list-disc ml-8">
		<li><code>auto</code> - The plugin will use the player's locale.</li>
		<li>
			<code>custom</code> - The plugin will use the language specified in the custom language file.
		</li>
		<li><code>silent</code> - The plugin won't output any messages.</li>
		<li>
			<code>[locale_code]</code> - The plugin will use that locale, for example <code>en_us</code>
			or
			<code>pt_br</code>.
		</li>
	</ul>

	<h3 class="text-2xl my-4">Jukebox behaviour</h3>

	<p>The behaviour of the jukebox. You can use the following values:</p>

	<ul class="list-disc ml-8">
		<li><code>vanilla</code> - Use the vanilla jukebox behaviour.</li>
		<li><code>gui</code> - Use the custom GUI when interacting with a jukebox.</li>
	</ul>

	<h3 class="text-2xl my-4">Jukebox GUI style</h3>

	<p>The style of the jukebox GUI. You can use the following values:</p>

	<ul class="list-disc ml-8">
		<li><code>scroll-vertical</code> - Scroll vertically.</li>
		<li><code>scroll-horizontal</code> - Scroll horizontally.</li>
		<li><code>page-vertical</code> - Page vertically.</li>
		<li><code>page-horizontal</code> - Page horizontally.</li>
	</ul>

	<h3 class="text-2xl my-4">Jukebox GUI size</h3>

	<p>
		The maximum amount of items that can be added to a jukebox GUI. You can use any positive integer
		value; the default is <code>96</code>.
	</p>

	<h3 class="text-2xl my-4">Disable music overlap</h3>

	<p>
		If set to true, the plugin will not play music if there is already music playing. You can use
		the following values:
	</p>

	<ul class="list-disc ml-8">
		<li><code>true</code> - The plugin will not play music if there is already music playing.</li>
		<li>
			<code>false</code> - The plugin will play music even if there is already music playing.
		</li>
	</ul>

	<h3 class="text-2xl my-4">Jukebox range</h3>

	<p>
		Sets the maximum distance in blocks at which players can hear a disc played at a location. The
		default is <code>64</code>. The config description notes that values of <code>0</code> or less are
		intended to play the music for everyone on the server. Playing directly to a specific player is not
		affected by the range. Only works if the audio is mono; for NBS discs the value is passed to NoteBlockAPI
		as the song player distance.
	</p>

	<h3 class="text-2xl my-4">Disc modify item name</h3>

	<p>
		If set to true, the plugin sets the item name to the disc name and author instead of putting
		them in the lore. This is useful if you use InteractionVisualizer to show custom disc names over
		jukeboxes. Default: <code>false</code>.
	</p>

	<h3 class="text-2xl my-4">Disc loot tables limit</h3>

	<p>
		Sets the maximum amount of discs that can be found in containers. You can use a JSON object
		mapping loot table ids to a maximum amount. If a loot table is not listed, the value for
		<code>chests/*</code> is used when present; otherwise the default is <code>2</code>.
	</p>

	<pre class="docs-pre"><code class="language-json"
			>{`{
    "chests/ancient_city": 2,
    "chests/simple_dungeon": 1,
    "chests/*": 3
}`}</code
		></pre>

	<h3 class="text-2xl my-4">Disc fragments loot tables limit</h3>

	<p>
		Sets the maximum amount of disc fragments that can be found in containers. Uses the same JSON
		object format as the disc limit above. If a loot table is not listed, the value for
		<code>chests/*</code> is used when present; otherwise the default is <code>3</code>.
	</p>

	<pre class="docs-pre"><code class="language-json"
			>{`{
    "chests/ancient_city": 3,
    "chests/*": 2
}`}</code
		></pre>

	<h3 class="text-2xl my-4">Force resource pack</h3>

	<p>
		If set to true, the plugin will force players to use the resource pack. If the player declines
		or the download fails, they will be kicked. You can use the following values:
	</p>

	<ul class="list-disc ml-8">
		<li><code>true</code> - The plugin will force players to use the resource pack.</li>
		<li><code>false</code> - The plugin will not force players to use the resource pack.</li>
	</ul>

	<h3 class="text-2xl my-4">Resource pack URL</h3>

	<p>
		If set, the plugin uses this URL instead of the <code>resource-pack</code> value in
		<code>server.properties</code> when it needs to download a resource pack to read
		<code>jext.json</code> and <code>jext.nbs.json</code> from it. Leave empty to use the server's configured
		resource pack.
	</p>

	<h3 class="text-2xl my-4">Resource pack hash</h3>

	<p>
		The hash used for the resource pack at <code>resource-pack-url</code>. This value is only used
		when <code>resource-pack-url</code> is set; otherwise the plugin uses the
		<code>resource-pack-sha1</code> value from <code>server.properties</code>. When set, downloaded
		packs are cached in the <code>caches</code> folder under a filename based on this hash. When no
		hash is available, the pack is cached as <code>current.zip</code> and downloaded again on every reload.
	</p>

	<h3 class="text-2xl my-4">Geyser standalone ip and port</h3>

	<p>
		If set to <code>ip:port</code>, the plugin will connect to the JEXT Geyser extension running in
		a Geyser standalone instance at that address (the Geyser Bedrock listener port). This requires
		the JEXT extension to be installed and enabled in Geyser. When empty, the plugin tries to use
		Geyser-Spigot if it is installed.
	</p>

	<h3 class="text-2xl my-4">Check for updates</h3>

	<p>
		If set to true, the plugin will check for updates on startup. You can use the following values:
	</p>

	<ul class="list-disc ml-8">
		<li><code>true</code> - The plugin will check for updates on startup.</li>
		<li><code>false</code> - The plugin will not check for updates on startup.</li>
	</ul>

	<h3 class="text-2xl my-4">Allow metrics</h3>

	<p>
		If set to true, the plugin will send metrics to bStats. Please consider enabling this, as it
		helps me improve the plugin. You can use the following values:
	</p>

	<ul class="list-disc ml-8">
		<li><code>true</code> - The plugin will send metrics to bStats.</li>
		<li><code>false</code> - The plugin will not send metrics to bStats.</li>
	</ul>

	<h3 class="text-2xl my-4">Enable resource pack host</h3>

	<p>
		If set to true, the plugin serves <code>plugins/JukeboxExtendedReborn/resource-pack.zip</code>
		at
		<code>/resource-pack.zip</code> and, when <code>web-interface-api-enabled</code> is also true, sends
		it to players when they join. You can use the following values:
	</p>

	<ul class="list-disc ml-8">
		<li>
			<code>true</code> - The plugin will host the resource pack and automatically send it to players.
		</li>
		<li><code>false</code> - The plugin will not host the resource pack.</li>
	</ul>

	<h3 class="text-2xl my-4">Web interface port</h3>

	<p>
		The port the web interface api & resource pack will be hosted on. The default is
		<code>9871</code>. You can use any valid port number.
	</p>

	<h3 class="text-2xl my-4">Web interface base url</h3>

	<p>
		If set, the plugin uses this custom base URL when building links for the WebUI and resource pack
		host. Include the scheme and port if needed, for example
		<code>https://example.com:9871</code>. If empty, the plugin uses the server IP from
		<code>server.properties</code>, the local host address, or <code>127.0.0.1</code> as a fallback.
	</p>

	<h3 class="text-2xl my-4">Web interface api enabled</h3>

	<p>
		If set to true, the plugin will have a REST api running to edit the discs settings and the
		config. You can use the following values:
	</p>

	<ul class="list-disc ml-8">
		<li><code>true</code> - The plugin will have a REST api running.</li>
		<li><code>false</code> - The plugin will not have a REST api running.</li>
	</ul>

	<h3 class="text-2xl my-4">Web interface password</h3>

	<p>
		The password required to access the web interface api. If this value is left blank when the
		plugin starts, a random 32-character password is generated, saved to the config, and printed to
		the server console. You can also set any custom password here.
	</p>
</DocsArticle>
