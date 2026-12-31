<script lang="ts">
	import DocsArticle from '$lib/components/docs/DocsArticle.svelte';
	import TabbedJsonBlock from '$lib/components/docs/TabbedJsonBlock.svelte';
	import hljs from 'highlight.js/lib/core';
	import json from 'highlight.js/lib/languages/json';
	import { onMount } from 'svelte';

	hljs.registerLanguage('json', json);

	onMount(() => {
		hljs.highlightAll();
	});
</script>

<DocsArticle title="REST API">
	<h1 class="text-4xl mb-4">REST API</h1>

	<p>
		The REST API is used to interact with the JEXT plugin. It is used to upload discs, apply
		resource packs and more remotely. The API runs on
		<code>http://&lt;server-ip&gt;:&lt;web-interface-port&gt;</code> (port <code>9871</code> by
		default) when <code>web-interface-api-enabled</code> is true, and is secured with a bearer token
		that you can get by connecting to the server with the
		<code>web-interface-password</code>.
	</p>

	<p>
		Bearer tokens expire after 12 hours, after that you'll have to connect again. Sessions are bound
		to the client IP address. When using the API from the browser, requests are only allowed from
		the official web UI (<code>https://spartacus04.github.io</code>) and from
		<code>localhost</code>, <code>127.0.0.1</code>, or <code>[::1]</code> addresses; non-browser integrations
		are not affected.
	</p>

	<p>Here is a list of all available endpoints:</p>

	<h3 class="text-2xl mt-4">Authentication</h3>

	<div class="endpoint-card">
		<h4><b class="text-red-500">POST</b> <span>/connect</span></h4>

		<blockquote>
			Connects to the JEXT server. The returned bearer token is valid for 12 hours.
		</blockquote>

		<h5>Request</h5>

		<p>Body (plain text password, max 4096 bytes):</p>

		<pre class="docs-pre"><code>SuperSecretJextPassword</code></pre>

		<h5>Response</h5>

		<TabbedJsonBlock
			tabs={['200', '401', '413', '429']}
			tabsContents={[
				`
TheSuperSecretJextBearerToken
                    `,
				`
401 Unauthorized
                    `,
				`
413 Payload Too Large
                    `,
				`
429 Too Many Requests
Retry-After: 600
                    `
			]}
		/>

		<p class="mt-2 text-sm">
			The response body on success is the raw token. Returns <code>401</code> when the password is
			wrong, <code>413</code> when the request body is larger than 4096 bytes, and
			<code>429 Too Many Requests</code> after 5 failed login attempts from the same address within
			10 minutes. Follow the <code>Retry-After</code> header before retrying. A successful login clears
			the failed attempt counter.
		</p>
	</div>

	<div class="endpoint-card">
		<h4><b class="text-red-500">POST</b> <span>/disconnect</span></h4>

		<blockquote>Disconnects from the JEXT server.</blockquote>

		<h5>Request</h5>

		<p>Headers:</p>

		<pre class="docs-pre"><code>Authorization: Bearer TheSuperSecretJextBearerToken</code></pre>

		<h5>Response</h5>

		<TabbedJsonBlock
			tabs={['204', '401']}
			tabsContents={[
				`
(empty)
                    `,
				`
401 Unauthorized
                    `
			]}
		/>
	</div>

	<div class="endpoint-card">
		<h4><b class="text-blue-500">GET</b> <span>/health</span></h4>

		<blockquote>
			Checks the health of the JEXT server. If a bearer token is sent, the response is 401 when the
			token is not registered or has expired.
		</blockquote>

		<h5>Request</h5>

		<p>Headers:</p>

		<pre class="docs-pre"><code>Authorization: Bearer TheSuperSecretJextBearerToken (optional)</code
			></pre>

		<h5>Response</h5>

		<TabbedJsonBlock
			tabs={['204', '401']}
			tabsContents={[
				`
(empty)
                    `,
				`
401 Unauthorized
                    `
			]}
		/>
	</div>

	<h3 class="text-2xl mt-4">Configuration</h3>

	<div class="endpoint-card">
		<h4><b class="text-blue-500">GET</b> <span>/config/read</span></h4>

		<blockquote>
			Reads the current config, including key, description, value, default value and enum values.
		</blockquote>

		<h5>Request</h5>

		<p>Headers:</p>

		<pre class="docs-pre"><code>Authorization: Bearer TheSuperSecretJextBearerToken</code></pre>

		<h5>Response</h5>

		<TabbedJsonBlock
			tabs={['200', '401']}
			tabsContents={[
				`
[
    {
        "name": "Language mode",
        "id": "lang",
        "description": "If set to auto, the plugin will use the player's locale; if set to silent, the plugin won't output any messages; if set to custom the plugin will use the language specified in the custom language file; If set to a locale, the plugin will use that locale.",
        "value": "auto",
        "defaultValue": "auto",
        "enumValues": ["auto", "custom", "silent", "af_za", "ar_sa", "ca_es", ...]
    },
    {
        "name": "Jukebox GUI size",
        "id": "jukebox-gui-size",
        "description": "Sets the maximum amount of items that can be added to a jukebox GUI.",
        "value": 96,
        "defaultValue": 96
    },
    ...
]
                    `,
				`
401 Unauthorized
                    `
			]}
		/>
	</div>

	<div class="endpoint-card">
		<h4><b class="text-red-500">POST</b> <span>/config/apply</span></h4>

		<blockquote>
			Applies a new config using a JSON body in the same format as <code>config.json</code>. It
			returns 400 when the body is not a valid config, and 413 when the request body is bigger than
			1 MiB. Applying a config also reloads the web server and metrics.
		</blockquote>

		<h5>Request</h5>

		<p>Headers:</p>

		<pre class="docs-pre"><code>Authorization: Bearer TheSuperSecretJextBearerToken</code></pre>

		<p>Body:</p>

		<pre class="docs-pre"><code class="language-json"
				>{`{
    "lang": "auto",
    "jukebox-gui-size": 64,
    ...
}`}</code
			></pre>

		<h5>Response</h5>

		<TabbedJsonBlock
			tabs={['204', '400', '401', '413']}
			tabsContents={[
				`
(empty)
                    `,
				`
(empty)
                    `,
				`
401 Unauthorized
                    `,
				`
413 Payload Too Large
                    `
			]}
		/>
	</div>

	<h3 class="text-2xl mt-4">Discs</h3>

	<div class="endpoint-card">
		<h4><b class="text-blue-500">GET</b> <span>/discs/read</span></h4>

		<blockquote>
			Returns the current resource pack. If <code>enable-resource-pack-host</code> is enabled, this
			is <code>resource-pack.zip</code> from the plugin directory (404 if it is missing); otherwise
			it is the cached downloaded pack from the <code>caches</code> directory (404 if it is missing).
		</blockquote>

		<h5>Request</h5>

		<p>Headers:</p>

		<pre class="docs-pre"><code>Authorization: Bearer TheSuperSecretJextBearerToken</code></pre>

		<h5>Response</h5>

		<TabbedJsonBlock
			tabs={['200', '404', '401']}
			tabsContents={[
				`
(resource pack binary data)
                    `,
				`
(empty)
                    `,
				`
401 Unauthorized
                    `
			]}
		/>
	</div>

	<div class="endpoint-card">
		<h4><b class="text-red-500">POST</b> <span>/discs/apply</span></h4>

		<blockquote>
			Applies a new Java Edition resource pack. The body is written to
			<code>resource-pack.zip</code>, discs and the Jukebox GUI are reloaded, and online players are
			sent the new pack. Request bodies bigger than 2000 MiB (about 2 GB) are rejected.
		</blockquote>

		<h5>Request</h5>

		<p>Headers:</p>

		<pre class="docs-pre"><code>Authorization: Bearer TheSuperSecretJextBearerToken</code></pre>

		<p>Body:</p>

		<pre class="docs-pre"><code>(resource pack binary data)</code></pre>

		<h5>Response</h5>

		<TabbedJsonBlock
			tabs={['204', '401', '413']}
			tabsContents={[
				`
(empty)
                    `,
				`
401 Unauthorized
                    `,
				`
413 Payload Too Large
                    `
			]}
		/>
	</div>

	<div class="endpoint-card">
		<h4><b class="text-red-500">POST</b> <span>/discs/applygeyser</span></h4>

		<blockquote>
			Applies a Bedrock Edition resource pack for Geyser. With Geyser-Spigot it writes
			<code>packs/jext_resources.mcpack</code> in Geyser's data folder; with Geyser standalone it sends
			the pack to the JEXT extension. Request bodies bigger than 2000 MiB (about 2 GB) are rejected. Geyser
			may require a restart to apply the resource pack changes.
		</blockquote>

		<h5>Request</h5>

		<p>Headers:</p>

		<pre class="docs-pre"><code>Authorization: Bearer TheSuperSecretJextBearerToken</code></pre>

		<p>Body:</p>

		<pre class="docs-pre"><code>(bedrock resource pack binary data)</code></pre>

		<h5>Response</h5>

		<TabbedJsonBlock
			tabs={['204', '401', '413']}
			tabsContents={[
				`
(empty)
                    `,
				`
401 Unauthorized
                    `,
				`
413 Payload Too Large
                    `
			]}
		/>
	</div>

	<div class="endpoint-card">
		<h4><b class="text-blue-500">GET</b> <span>/resource-pack.zip</span></h4>

		<blockquote>
			Returns the current <code>resource-pack.zip</code> from the plugin directory. This endpoint
			does not require authentication and is only registered when
			<code>enable-resource-pack-host</code> is enabled.
		</blockquote>

		<h5>Response</h5>

		<TabbedJsonBlock
			tabs={['200', '404']}
			tabsContents={[
				`
(resource pack binary data)
                    `,
				`
(empty)
                    `
			]}
		/>
	</div>
</DocsArticle>
