<script lang="ts">
	import DocsArticle from '$lib/components/docs/DocsArticle.svelte';
	import { base } from '$app/paths';
	import { warning } from '$lib/assets';
</script>

<DocsArticle title="DESKTOP APP & REMOTE CONTROL">
	<p>
		The desktop app includes the same disc generator and resource pack manager as the WebUI, but
		runs natively on Windows, macOS, and Linux. It adds a few quality-of-life features that aren't
		available in the browser and can also connect to a server's Web API to manage the plugin
		remotely.
	</p>

	<h2 class="text-4xl my-4">Desktop-only features</h2>

	<h3 class="text-2xl my-4">Faster generation speed</h3>

	<p>
		The desktop app uses a native FFmpeg binary instead of the WebUI's WebAssembly build, so
		converting audio and generating resource packs is much faster.
	</p>

	<h3 class="text-2xl my-4">Direct download from YouTube/SoundCloud</h3>

	<p>
		The desktop app uses yt-dlp to download music directly from YouTube and SoundCloud, as well as
		other platforms supported by yt-dlp (not all of them are tested, so support isn't guaranteed).
		You can paste a track, playlist, or album URL. Discs downloaded this way get their metadata from
		the source and use the video thumbnail to generate the disc and fragment textures.
	</p>

	<h3 class="text-2xl my-4">Community disc packs</h3>

	<p>
		The desktop app can download and import the community disc packs listed in the Community Packs
		tab, so you can add them to your resource pack without manually downloading them first.
	</p>

	<h3 class="text-2xl my-4">Exports history</h3>

	<p>
		The desktop app saves the last 15 Java resource packs you exported in its local cache. From the
		Recent Exports tab you can import just the discs from an old export, or import the discs and
		resource pack settings together.
	</p>

	<h3 class="text-2xl my-4">Bulk importing</h3>

	<p>
		The desktop app can bulk import discs from a CSV index file. This is useful when you already
		have a collection of audio files and textures to add. See the
		<a class="text-blue-400" href={`${base}/docs/bulk-import`}>bulk import documentation</a> for the CSV
		format.
	</p>

	<h2 class="text-4xl my-4">Remote control</h2>

	<p>
		The desktop app can connect to the plugin's Web API using the server address and the
		<code>web-interface-password</code>. Once connected, it imports the server's current discs and
		lets you edit the plugin configuration and discs on the fly. After generating a pack, it can
		also apply the Java resource pack (and the Bedrock pack when Geyser support is configured)
		directly to the server without restarting it. Geyser may still need a restart to apply resource
		pack changes.
	</p>

	<div class="docs-callout docs-callout-warning">
		<div class="flex gap-4 items-start">
			<img src={warning} alt="warning" />
			<div id="popup">
				Keep in mind that on some server hosts you may not be able to use remote control due to the
				way the server is set up. If you can't connect to the server, make sure
				<code>web-interface-api-enabled</code> is enabled in the plugin config, that the Web API
				port is open, and that the address and password are correct. If you're still having issues,
				contact your server host.<br />
				Do not contact me about this issue as I can't help you with it, unless you're absolutely sure
				that the issue is on my end. All issues related to connection problems will be marked as invalid
				and closed.
			</div>
		</div>
	</div>
</DocsArticle>

<style>
	#popup {
		text-shadow: 0 0 5px rgba(0, 0, 0, 0.5);
	}
</style>
