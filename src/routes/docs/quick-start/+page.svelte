<script lang="ts">
	import DocsArticle from '$lib/components/docs/DocsArticle.svelte';
	import { base } from '$app/paths';
	import {
		spigotmc,
		modrinth,
		hangar,
		hand_helping,
		warning,
		flame,
		github_icon
	} from '$lib/assets';
</script>

<DocsArticle title="QUICK START">
	<h2 class="text-4xl mb-4">Downloading and installing the plugin</h2>

	You can download the plugin from any of these sources:

	<div
		class="grid grid-cols-1 sm:grid-cols-2 lg:!grid-cols-4 bg-surface-background rounded-3xl [&>*]:p-4 my-4"
	>
		<a
			class="flex flex-col items-center justify-center hover:bg-surface-separator gap-2 rounded-l-3xl"
			href="https://www.spigotmc.org/resources/jukebox-extended-reborn-add-custom-music-discs.103219/"
			target="_blank"
		>
			<span class="aspect-square w-full max-w-[220px]"
				><img
					src={spigotmc}
					alt="github"
					srcset=""
					class="h-full w-full object-contain [image-rendering:auto]"
				/></span
			>
			<span>Spigot MC</span>
		</a>
		<a
			class="flex flex-col items-center justify-center border-cyan-500 border-4 gap-2 hover:bg-surface-separator"
			href="https://modrinth.com/plugin/jukebox-extended-reborn"
			target="_blank"
		>
			<span class="aspect-square w-full max-w-[220px]"
				><img
					src={modrinth}
					alt="github"
					srcset=""
					class="h-full w-full object-contain [image-rendering:auto]"
				/></span
			>
			<span>Modrinth</span>
		</a>
		<a
			class="flex flex-col items-center justify-center hover:bg-surface-separator gap-2"
			href="https://hangar.papermc.io/spartacus04/JukeboxExtendedReborn"
			target="_blank"
		>
			<span class="aspect-square w-full max-w-[220px]"
				><img
					src={hangar}
					alt="github"
					srcset=""
					class="h-full w-full object-contain [image-rendering:auto]"
				/></span
			>
			<span>Hangar</span>
		</a>
		<a
			class="flex flex-col items-center justify-center hover:bg-surface-separator gap-2 rounded-r-3xl"
			href="https://github.com/spartacus04/jext-reborn/releases/latest"
			target="_blank"
		>
			<span class="aspect-square w-full max-w-[220px]"
				><img
					src={github_icon}
					alt="github"
					srcset=""
					class="h-full w-full object-contain [image-rendering:auto]"
				/></span
			>
			<span>Github</span>
		</a>
	</div>

	<p>
		You also need to download <b>PacketEvents</b> as it's one of the
		<b class="underline">required</b> dependencies, you can download it from any of these sources:
	</p>

	<div class="grid grid-cols-1 sm:grid-cols-3 bg-surface-background rounded-3xl [&>*]:p-4 my-4">
		<a
			class="flex flex-col items-center justify-center hover:bg-surface-separator gap-2 rounded-l-3xl"
			href="https://www.spigotmc.org/resources/packetevents-api.80279/"
			target="_blank"
		>
			<span class="aspect-square w-full max-w-[220px]"
				><img
					src={spigotmc}
					alt="github"
					srcset=""
					class="h-full w-full object-contain [image-rendering:auto]"
				/></span
			>
			<span>Spigot MC</span>
		</a>
		<a
			class="flex flex-col items-center justify-center hover:bg-surface-separator gap-2"
			href="https://modrinth.com/plugin/packetevents"
			target="_blank"
		>
			<span class="aspect-square w-full max-w-[220px]"
				><img
					src={modrinth}
					alt="github"
					srcset=""
					class="h-full w-full object-contain [image-rendering:auto]"
				/></span
			>
			<span>Modrinth</span>
		</a>
		<a
			class="flex flex-col items-center justify-center hover:bg-surface-separator gap-2 rounded-r-3xl"
			href="https://github.com/retrooper/packetevents/releases/latest"
			target="_blank"
		>
			<span class="aspect-square w-full max-w-[220px]"
				><img
					src={github_icon}
					alt="github"
					srcset=""
					class="h-full w-full object-contain [image-rendering:auto]"
				/></span
			>
			<span>Github</span>
		</a>
	</div>

	<!-- blue thing saying that modrinth supports developers without accordion -->

	<div class="docs-callout docs-callout-info">
		<div class="flex gap-4 items-start">
			<img src={hand_helping} alt="warning" />
			<div id="popup">
				Did you know that Modrinth runs a monetization program? That means that for each free
				download from modrinth the developer gets paid a few cents! That's not a lot, but it can
				help me improve the plugin faster and be a bit more motivated.
			</div>
		</div>
	</div>

	<!-- popup for protocollib version not supported -->

	<div class="docs-callout docs-callout-warning">
		<div class="flex gap-4 items-start">
			<img src={warning} alt="warning" />
			<div id="popup">
				Versions of JEXT Reborn before 2.1.10 require ProtocolLib instead of PacketEvents. You can
				find the latest version of ProtocolLib on any of these sources:

				<div
					class="grid grid-cols-1 sm:grid-cols-3 bg-surface-background rounded-3xl [&>*]:p-4 my-4"
				>
					<a
						class="flex flex-col items-center justify-center hover:bg-surface-separator gap-2 rounded-l-3xl"
						href="https://www.spigotmc.org/resources/protocollib.1997/"
						target="_blank"
					>
						<span class="aspect-square w-full max-w-[220px]"
							><img
								src={spigotmc}
								alt="github"
								srcset=""
								class="h-full w-full object-contain [image-rendering:auto]"
							/></span
						>
						<span>Spigot MC</span>
					</a>
					<a
						class="flex flex-col items-center justify-center hover:bg-surface-separator gap-2"
						href="https://hangar.papermc.io/dmulloy2/ProtocolLib"
						target="_blank"
					>
						<span class="aspect-square w-full max-w-[220px]"
							><img
								src={hangar}
								alt="github"
								srcset=""
								class="h-full w-full object-contain [image-rendering:auto]"
							/></span
						>
						<span>Hangar</span>
					</a>
					<a
						class="flex flex-col items-center justify-center hover:bg-surface-separator gap-2 rounded-r-3xl"
						href="https://github.com/dmulloy2/ProtocolLib/releases/latest"
						target="_blank"
					>
						<span class="aspect-square w-full max-w-[220px]"
							><img
								src={github_icon}
								alt="github"
								srcset=""
								class="h-full w-full object-contain [image-rendering:auto]"
							/></span
						>
						<span>Github</span>
					</a>
				</div>

				Sometimes ProtocolLib gets updated for later versions but the actual update doesn't get
				published until later dates. You can download these updated versions from the latest
				successful compilation on their Jenkins CI (<a
					href="https://ci.dmulloy2.net/job/ProtocolLib/"
					class="text-blue-400"
					target="_blank">here!</a
				>). Be warned though, these versions may be unstable or sometimes not even work.
			</div>
		</div>
	</div>

	<p>
		Once you have the plugin, drop it in your plugins folder and restart the server. You should see
		this message in the server output:
	</p>

	<pre class="docs-pre"><code
			><span class="text-mc-light-green">[JEXT]</span
			> Enabled Jukebox Extended Reborn, Do Re Mi!</code
		></pre>

	<p>
		The plugin should work on every Spigot-flavoured server (Spigot, Paper, Purpur, Folia & more).
		You are now ready to configure it!
	</p>

	<h2 class="text-4xl my-4">Configuring the plugin</h2>

	<p>
		The plugin comes with a default configuration file that you can use as a base, you can find it
		in the <code>plugins/JukeboxExtendedReborn</code> folder. You can edit it with any text editor,
		and you can check out the
		<a href="{base}/docs/configuration" class="text-blue-400">config documentation</a> for more information
		on how to configure the plugin.
	</p>

	<!-- popup that tells that you can use the desktop app green -->

	<div class="docs-callout docs-callout-tip">
		<div class="flex gap-4 items-start">
			<img src={flame} alt="warning" />
			<div id="popup">
				You can also use the desktop app to configure the plugin! Check out the <a
					href="{base}/docs/desktop-app"
					class="text-blue-400">desktop app documentation</a
				> for more information.
			</div>
		</div>
	</div>

	<h2 class="text-4xl my-4">Adding your first custom disc</h2>

	<!-- remove the manual disc loading method, show the self host option first and the built in resource pack host later -->

	<p>
		The WebUI is the easiest way to add custom discs to the plugin, you can access it <a
			href={base}
			class="text-blue-400">here</a
		>. You can add discs by pressing the big + button in the "discs" tab and uploading audio files,
		<code>.nbs</code>
		files, an existing JEXT resource pack (<code>.zip</code>), or a saved project file (<code
			>.json</code
		>). The WebUI will handle the rest. You can then edit and customize each disc to your liking.
		You can also customize the generated resource pack in the "Resource pack manager", which lets
		you merge and configure other resource packs with the generated one. After finishing your
		configuration, click the "Generate" button to download your resource packs.
	</p>

	<!-- popup that shows an alternative to the webui: altought not recomended -->

	<div class="docs-callout docs-callout-warning">
		<div class="flex gap-4 items-start">
			<img src={warning} alt="warning" />
			<div id="popup">
				Although it's not recommended, you can also add custom discs manually using a
				<code>jext.json</code> file (and optionally <code>jext.nbs.json</code>) at the root of a
				resource pack. Check out the
				<a href="{base}/docs/manual-setup" class="text-blue-400"
					>manual resource pack documentation</a
				> for more information on how to build the pack.
			</div>
		</div>
	</div>

	<p>
		To apply the new Java resource pack, upload it somewhere and set <code>resource-pack=</code>
		in <code>server.properties</code> (or set <code>resource-pack-url</code> in the plugin config).
		The plugin will download the pack and read its <code>jext.json</code> and
		<code>jext.nbs.json</code> metadata automatically. Alternatively, enable the built-in resource
		pack host (<code>enable-resource-pack-host</code>) and place the Java resource pack at
		<code>plugins/JukeboxExtendedReborn/resource-pack.zip</code>; the plugin will then serve and
		automatically send it to players.
	</p>

	<!-- popup that tells the user that the bedrock edition resourcepack is supposed to be used with geyser -->

	<div class="docs-callout docs-callout-tip">
		<div class="flex gap-4 items-start">
			<img src={flame} alt="warning" />
			<div id="popup">
				Use the Java Edition resource pack for normal Java players. If you want to support Bedrock
				Edition players, use <a href="https://geysermc.org/" class="text-blue-400">Geyser</a> and
				install the separate Bedrock/Geyser resource pack (<code>.mcpack</code>) generated by the
				WebUI or desktop app. See the
				<a href="{base}/docs/other-plugin-info" class="text-blue-400"
					>other plugin info documentation</a
				> for Geyser setup details.
			</div>
		</div>
	</div>

	<p>
		You are now finished with the quickstart guide! You can now explore the rest of the
		documentation to learn more about the plugin.
	</p>
</DocsArticle>

<style>
	#popup {
		text-shadow: 0 0 5px rgba(0, 0, 0, 0.5);
	}
</style>
