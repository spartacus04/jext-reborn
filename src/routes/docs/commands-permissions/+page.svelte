<script lang="ts">
	import DocsArticle from '$lib/components/docs/DocsArticle.svelte';
</script>

<DocsArticle title="COMMANDS & PERMISSIONS">
	<h2 class="text-4xl mb-4">Commands</h2>

	<div class="docs-table-wrap">
		<table>
			<thead>
				<tr>
					<th>Command & Usage</th>
					<th>Description</th>
					<th>Permission</th>
				</tr>
			</thead>
			<tbody>
				<tr>
					<td><code>/disc &lt;disc&gt;</code></td>
					<td>
						Gets the specified custom music disc and adds it to the player's inventory. Can only be
						used by a player.
					</td>
					<td><code>jext.disc</code></td>
				</tr>
				<tr>
					<td><code>/discgive &lt;players&gt; &lt;disc&gt; [amount]</code></td>
					<td>Gives the specified custom music disc to player(s). Defaults to 1 item.</td>
					<td><code>jext.disc.give</code></td>
				</tr>
				<tr>
					<td><code>/playmusic &lt;players&gt; &lt;disc&gt; [pitch] [volume]</code></td>
					<td>
						Plays the specified custom music to the selected player(s). Pitch and volume are
						optional and default to 1.0.
					</td>
					<td><code>jext.playmusic</code></td>
				</tr>
				<tr>
					<td><code>/playat &lt;disc&gt; &lt;x&gt; &lt;y&gt; &lt;z&gt; [pitch] [volume]</code></td>
					<td>
						Plays the specified custom music at a location. Pitch and volume are optional and
						default to 1.0. Can only be used by a player.
					</td>
					<td><code>jext.playat</code></td>
				</tr>
				<tr>
					<td><code>/stopmusic &lt;players&gt; [disc]</code></td>
					<td>
						Stops the specified custom music, or all custom music if no disc is specified, for the
						selected player(s).
					</td>
					<td><code>jext.stopmusic</code></td>
				</tr>
				<tr>
					<td><code>/jukeboxgui</code></td>
					<td>Opens a player-specific jukebox GUI. Can only be used by a player.</td>
					<td><code>jext.jukeboxgui</code></td>
				</tr>
				<tr>
					<td><code>/fragment &lt;disc&gt; [amount]</code></td>
					<td>
						Gives the player a fragment for the specified disc. Can only be used by a player and
						requires Minecraft 1.19 or newer. Only one fragment is added even if
						<code>amount</code> is specified.
					</td>
					<td><code>jext.fragment</code></td>
				</tr>
				<tr>
					<td><code>/fragmentgive &lt;players&gt; &lt;disc&gt; [amount]</code></td>
					<td>
						Gives player(s) fragments for the specified disc. Defaults to 1 item. Requires Minecraft
						1.19 or newer.
					</td>
					<td><code>jext.fragment.give</code></td>
				</tr>
				<tr>
					<td><code>/jextexport</code></td>
					<td>
						Exports the active resource pack to
						<code>plugins/JukeboxExtendedReborn/exported.zip</code>.
					</td>
					<td><code>jext.export</code></td>
				</tr>
				<tr>
					<td><code>/jextreload</code></td>
					<td>
						Reloads the plugin config, discs, integrations, metrics, web server, and Geyser
						integration.
					</td>
					<td><code>jext.reload</code></td>
				</tr>
				<tr>
					<td><code>/jextwebui [config|docs]</code></td>
					<td>
						Sends the player a link to the WebUI, optionally opening the config or documentation
						page. Requires the web interface API to be enabled.
					</td>
					<td><code>jext.webui</code></td>
				</tr>
				<tr>
					<td><code>/jextadmingui</code></td>
					<td
						>Opens the admin GUI listing custom discs and fragments. Can only be used by a player.</td
					>
					<td><code>jext.admingui</code></td>
				</tr>
				<tr>
					<td><code>/jext [subcommand]</code></td>
					<td>
						Accesses the sub-menu commands. With no subcommand it lists the available subcommands (<code
							>play</code
						>, <code>stop</code>, <code>gui</code>, <code>export</code>,
						<code>reload</code>, <code>webui</code>, <code>admingui</code>) and shows the plugin
						version.
					</td>
					<td>None (each subcommand checks its own permission)</td>
				</tr>
			</tbody>
		</table>
	</div>

	<h2 class="text-4xl mb-4 mt-8">Permissions</h2>

	<div class="docs-table-wrap">
		<table>
			<thead>
				<tr>
					<th>Permission</th>
					<th>Description</th>
					<th>Default</th>
				</tr>
			</thead>
			<tbody>
				<tr>
					<td><code>jext.*</code></td>
					<td>Gives access to all Jukebox Extended commands.</td>
					<td><code>op</code></td>
				</tr>
				<tr>
					<td><code>jext.disc</code></td>
					<td>Allows player to access all custom discs.</td>
					<td><code>op</code></td>
				</tr>
				<tr>
					<td><code>jext.disc.give</code></td>
					<td>Allows player to give others custom discs.</td>
					<td><code>op</code></td>
				</tr>
				<tr>
					<td><code>jext.playmusic</code></td>
					<td>Allows player to play custom music to players.</td>
					<td><code>op</code></td>
				</tr>
				<tr>
					<td><code>jext.playat</code></td>
					<td>Allows player to play custom music at a location.</td>
					<td><code>op</code></td>
				</tr>
				<tr>
					<td><code>jext.stopmusic</code></td>
					<td>Allows player to stop custom music.</td>
					<td><code>op</code></td>
				</tr>
				<tr>
					<td><code>jext.reload</code></td>
					<td>Allows player to reload the plugin.</td>
					<td><code>op</code></td>
				</tr>
				<tr>
					<td><code>jext.notifyupdate</code></td>
					<td>Notifies player of new updates on join.</td>
					<td><code>op</code></td>
				</tr>
				<tr>
					<td><code>jext.jukeboxgui</code></td>
					<td>Allows player to open the jukebox GUI.</td>
					<td><code>op</code></td>
				</tr>
				<tr>
					<td><code>jext.fragment</code></td>
					<td>Allows player to access all custom fragments.</td>
					<td><code>op</code></td>
				</tr>
				<tr>
					<td><code>jext.fragment.give</code></td>
					<td>Allows player to give others custom fragments.</td>
					<td><code>op</code></td>
				</tr>
				<tr>
					<td><code>jext.webui</code></td>
					<td>Allows player to access the WebUI.</td>
					<td><code>op</code></td>
				</tr>
				<tr>
					<td><code>jext.usejukebox</code></td>
					<td>Allows player to use jukeboxes.</td>
					<td><code>true</code></td>
				</tr>
				<tr>
					<td><code>jext.admingui</code></td>
					<td>Allows player to access the admin GUI.</td>
					<td><code>op</code></td>
				</tr>
				<tr>
					<td><code>jext.export</code></td>
					<td>Allows player to export the plugin resource pack.</td>
					<td><code>op</code></td>
				</tr>
			</tbody>
		</table>
	</div>
</DocsArticle>
