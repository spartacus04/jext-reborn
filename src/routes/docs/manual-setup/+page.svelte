<script lang="ts">
	import DocsArticle from '$lib/components/docs/DocsArticle.svelte';
	import { flame, warning } from '$lib/assets';
	import hljs from 'highlight.js/lib/core';
	import json from 'highlight.js/lib/languages/json';
	import { onMount } from 'svelte';

	hljs.registerLanguage('json', json);
	hljs.highlightAll();
	onMount(() => {
		hljs.highlightAll();
	});
</script>

<DocsArticle title="MANUAL RESOURCE PACK BUILDING">
	<h2 class="text-4xl mb-4">Manual resource pack configuration</h2>

	<p>
		If you don't want to use the website to generate the resource pack, you can create the resource
		pack yourself. This walkthrough is designed for people who have never worked with a resource
		pack.
	</p>

	<div class="docs-callout docs-callout-warning">
		<div class="flex gap-4 items-start">
			<img src={warning} alt="warning" />
			<div id="popup">
				This walkthrough will not cover the creation of a resource pack for Bedrock Edition. I'm
				sorry for the inconvenience, but you're on your own for that one...
				<br />
				If you are a bit experienced with code you can check out how to create a resource pack for Bedrock
				Edition from the
				<a
					href="https://github.com/spartacus04/jext-reborn/blob/gh-pages/src/lib/exporter/pluginExporter.ts"
					target="_blank"
					class="text-blue-400"
					rel="noopener noreferrer">source code</a
				>!
			</div>
		</div>
	</div>

	<h2 class="text-4xl my-4">Setting up the resource pack structure</h2>

	<p>
		First, create a directory for your resource pack. You can name it whatever you want, but it's
		recommended to name it something that makes sense to you. Inside the directory, create a
		<code class="code">pack.mcmeta</code> file and add the following contents:
	</p>

	<pre class="docs-pre"><code class="language-json text-[#b5cea8]"
			>{`{
    "pack": {
        "pack_format": (Your version),
        "description": "(Your description)"
    }
}`}</code
		></pre>

	<p>
		Replace <code class="code">(Your description)</code> with a description of your resource pack
		and <code class="code">(Your version)</code> with the pack version associated with your Minecraft
		version.
	</p>

	<div class="docs-callout docs-callout-tip">
		<div class="flex gap-4 items-start">
			<img src={flame} alt="warning" />
			<div id="popup">
				You can find a useful table for the pack format <a
					href="https://minecraft.wiki/w/Pack_format"
					target="_blank"
					class="text-blue-400"
					rel="noopener noreferrer">here</a
				>!
			</div>
		</div>
	</div>

	<p>
		Also create the <code class="code">jext.json</code> and
		<code class="code">jext.nbs.json</code> files at the root of the resource pack. The plugin reads disc
		metadata from these two files.
	</p>

	<p>
		Now create an <code class="code">assets/</code> directory inside the root resource pack
		directory, and inside it create a <code class="code">minecraft/</code> directory. Inside
		<code class="code">minecraft/</code> create a <code class="code">sounds.json</code> file, which
		we will edit later, along with the <code class="code">sounds/records</code>,
		<code class="code">models/item</code>, and <code class="code">textures/item</code>
		directories. You should now have a file structure like the following:
	</p>

	<pre class="docs-pre"><code class="language-plaintext"
			>{`Resource pack root/
├── pack.mcmeta
├── jext.json
├── jext.nbs.json
└── assets/
    └── minecraft/
        ├── sounds.json
        ├── models/
        │   └── item/
        ├── sounds/
        │   └── records/
        └── textures/
            └── item/`}</code
		></pre>

	<h2 class="text-4xl my-4">Adding custom music discs</h2>

	<p>Now that you have the resource pack structure set up, you can add your custom music discs.</p>

	<p>
		First, make sure the audio files are in <code class="code">.ogg</code> format without an embedded
		thumbnail/cover image.
	</p>

	<p>
		I'll demonstrate the process by adding two discs, but you can create as many discs as you want
		using this method.
	</p>

	<p>Open the <code class="code">jext.json</code> file and add the following contents:</p>

	<pre class="docs-pre"><code class="language-json"
			>{`[
    {
        "title": "Disc name",
        "author": "disc author",
        "duration": 100,
        "disc-namespace": "musicdiscname",
        "model-data": 1,
        "creeper-drop": true,
        "lores": [
            "lore added by disc",
            "each entry is a new line"
        ],
        "loot-tables": {
            "chests/ancient_city": 573
        },
        "fragment-loot-tables": {
            "chests/ancient_city": 573
        }
    },
    {
        "title": "disc 2",
        "author": "author of disc 2",
        "duration": 50,
        "disc-namespace": "musicdiscname2",
        "model-data": 2,
        "creeper-drop": true,
        "lores": [],
        "loot-tables": {},
        "fragment-loot-tables": {}
    }
]`}</code
		></pre>

	<ul class="list-disc list-inside my-4">
		<li>
			<code>duration</code>: The length of the disc audio in seconds.
		</li>
		<li>
			<code>disc-namespace</code>: A unique lowercase identifier for the disc. It is also used as
			the sound event name and in the names of the sound, model, and texture files.
		</li>
		<li>
			<code>model-data</code>: A positive, unique integer used as the item's custom model data.
		</li>
		<li>
			<code>creeper-drop</code>: Whether the disc can drop from Creepers.
		</li>
		<li>
			<code>lores</code>: Additional lore lines. Unless
			<code>disc-modify-item-name</code> is enabled, the plugin automatically adds
			<code>author - title</code> (or just <code>title</code> when no author is set) as the first lore
			line.
		</li>
		<li>
			<code>loot-tables</code> / <code>fragment-loot-tables</code>: JSON objects mapping loot table
			ids (without the <code>minecraft:</code> prefix, for example
			<code>chests/ancient_city</code>) to the chance to find the disc/fragment, out of 1000. For
			example, <code>573</code> means a 57.3% chance.
		</li>
	</ul>

	<p>
		Next, open the <code class="code">assets/minecraft/sounds.json</code> file and add the following contents:
	</p>

	<pre class="docs-pre"><code class="language-json"
			>{`{
    "musicdiscname": {
        "sounds": [
            {
                "name": "records/musicdiscname",
                "stream": true
            }
        ]
    },
    "musicdiscname2": {
        "sounds": [
            {
                "name": "records/musicdiscname2",
                "stream": true
            }
        ]
    }
}`}</code
		></pre>

	<p>
		The keys in <code class="code">sounds.json</code> must match each disc's
		<code class="code">disc-namespace</code>. The <code class="code">name</code> entry is relative
		to <code class="code">assets/minecraft/sounds/</code>: for example,
		<code class="code">records/musicdiscname</code> maps to
		<code class="code">assets/minecraft/sounds/records/musicdiscname.ogg</code>. Audio files must be
		in <code class="code">.ogg</code> format.
	</p>

	<h2 class="text-4xl my-4">Adding custom NBS discs</h2>

	<p>
		If you want to, you can also add custom NBS discs. The process is similar to adding custom music
		discs, but with a few differences. You need the NoteBlockAPI plugin installed on the server to
		use NBS discs.
	</p>

	<p>
		Open the <code class="code">jext.nbs.json</code> file and add the following contents:
	</p>

	<pre class="docs-pre"><code class="language-json"
			>{`[
    {
        "title": "Nbs Disc name",
        "author": "disc author",
        "disc-namespace": "nbsmusicdiscname",
        "model-data": 1,
        "creeper-drop": true,
        "lores": [
            "lore added by disc",
            "each entry is a new line"
        ],
        "loot-tables": {
            "chests/ancient_city": 573
        },
        "fragment-loot-tables": {
            "chests/ancient_city": 573
        }
    },
    {
        "title": "nbs disc 2",
        "author": "author of disc 2",
        "disc-namespace": "nbsmusicdiscname2",
        "model-data": 2,
        "creeper-drop": true,
        "lores": [],
        "loot-tables": {},
        "fragment-loot-tables": {}
    }
]`}</code
		></pre>

	<p>
		NBS metadata has the same fields as music disc metadata, except that it has no
		<code class="code">duration</code> (the duration is read from the NBS file). The
		<code class="code">disc-namespace</code> must match the lowercase <code class="code">.nbs</code>
		file name and be unique across both music discs and NBS discs. If an
		<code class="code">.nbs</code>
		file has no matching metadata entry, the plugin creates one using the NBS file's embedded title, author,
		and description and saves it to the plugin's <code class="code">nbs.json</code>.
	</p>

	<p>
		Place the <code class="code">.nbs</code> files in
		<code class="code">plugins/JukeboxExtendedReborn/nbs/</code> on your server, naming each file
		<code class="code">&lt;disc-namespace&gt;.nbs</code> (for example
		<code class="code">nbsmusicdiscname.nbs</code>). The plugin lowercases file names in that
		folder. The website exporter also copies NBS files into the resource pack under
		<code class="code">assets/jext/</code>, but the server plugin does not load songs from the pack;
		it still needs the files in its <code class="code">nbs</code> folder.
	</p>

	<h2 class="text-4xl my-4">Adding custom disc and fragment textures</h2>

	<p>
		Create a <code class="code">assets/minecraft/models/item/music_disc_11.json</code> file and add the
		following contents:
	</p>

	<pre class="docs-pre"><code class="language-json"
			>{`{
    "parent": "item/generated",
    "textures": {
        "layer0": "item/music_disc_11"
    },
    "overrides": [
        {
            "predicate": {
                "custom_model_data": 1
            },
            "model": "item/music_disc_musicdiscname"
        },
        {
            "predicate": {
                "custom_model_data": 2
            },
            "model": "item/music_disc_musicdiscname2"
        }
    ]
}`}</code
		></pre>

	<p>
		Each override's <code class="code">custom_model_data</code> must match the disc's
		<code class="code">model-data</code>, and the model name must point to the model file you will
		create below.
	</p>

	<p>
		If you want to add custom disc fragments, do the same with the
		<code class="code">assets/minecraft/models/item/disc_fragment_5.json</code> file:
	</p>

	<pre class="docs-pre"><code class="language-json"
			>{`{
    "parent": "item/generated",
    "textures": {
        "layer0": "item/disc_fragment_5"
    },
    "overrides": [
        {
            "predicate": {
                "custom_model_data": 1
            },
            "model": "item/fragment_musicdiscname"
        },
        {
            "predicate": {
                "custom_model_data": 2
            },
            "model": "item/fragment_musicdiscname2"
        }
    ]
}`}</code
		></pre>

	<p>
		On newer Minecraft versions (1.21.4+), item definitions are also used. Create
		<code class="code">assets/minecraft/items/music_disc_11.json</code>:
	</p>

	<pre class="docs-pre"><code class="language-json"
			>{`{
    "model": {
        "type": "range_dispatch",
        "property": "custom_model_data",
        "fallback": {
            "type": "model",
            "model": "item/music_disc_11"
        },
        "entries": [
            {
                "threshold": 1,
                "model": {
                    "type": "model",
                    "model": "item/music_disc_musicdiscname"
                }
            },
            {
                "threshold": 2,
                "model": {
                    "type": "model",
                    "model": "item/music_disc_musicdiscname2"
                }
            }
        ]
    }
}`}</code
		></pre>

	<p>
		And <code class="code">assets/minecraft/items/disc_fragment_5.json</code> for fragments:
	</p>

	<pre class="docs-pre"><code class="language-json"
			>{`{
    "model": {
        "type": "range_dispatch",
        "property": "custom_model_data",
        "fallback": {
            "type": "model",
            "model": "item/disc_fragment_5"
        },
        "entries": [
            {
                "threshold": 1,
                "model": {
                    "type": "model",
                    "model": "item/fragment_musicdiscname"
                }
            },
            {
                "threshold": 2,
                "model": {
                    "type": "model",
                    "model": "item/fragment_musicdiscname2"
                }
            }
        ]
    }
}`}</code
		></pre>

	<p>
		Now create the model files in the <code class="code">assets/minecraft/models/item/</code>
		directory. For each disc, create <code class="code">music_disc_&lt;namespace&gt;.json</code>:
	</p>

	<pre class="docs-pre"><code class="language-json"
			>{`{
    "parent": "item/generated",
    "textures": {
        "layer0": "item/music_disc_musicdiscname"
    }
}`}</code
		></pre>

	<p>
		For each fragment, create <code class="code">fragment_&lt;namespace&gt;.json</code> pointing to the
		fragment texture:
	</p>

	<pre class="docs-pre"><code class="language-json"
			>{`{
    "parent": "item/generated",
    "textures": {
        "layer0": "item/fragment_musicdiscname"
    }
}`}</code
		></pre>

	<p>
		Finally, add the texture images in <code class="code">.png</code> format to
		<code class="code">assets/minecraft/textures/item/</code>, using the same names referenced by
		the models: <code class="code">music_disc_musicdiscname.png</code> and
		<code class="code">fragment_musicdiscname.png</code> for the first disc, and so on.
	</p>

	<p>Your resource pack tree should now look like this:</p>

	<pre class="docs-pre"><code class="language-plaintext"
			>{`Resource pack root/
├── pack.mcmeta
├── jext.json
├── jext.nbs.json
└── assets/
    ├── jext/
    │   └── nbsmusicdiscname.nbs (copy made by the website exporter; also place the file in plugins/JukeboxExtendedReborn/nbs/)
    └── minecraft/
        ├── sounds.json
        ├── items/
        │   ├── music_disc_11.json
        │   └── disc_fragment_5.json
        ├── models/
        │   └── item/
        │       ├── music_disc_11.json
        │       ├── disc_fragment_5.json
        │       ├── music_disc_musicdiscname.json
        │       ├── fragment_musicdiscname.json
        │       ├── music_disc_musicdiscname2.json
        │       └── fragment_musicdiscname2.json
        ├── sounds/
        │   └── records/
        │       ├── musicdiscname.ogg
        │       └── musicdiscname2.ogg
        └── textures/
            └── item/
                ├── music_disc_musicdiscname.png
                ├── fragment_musicdiscname.png
                ├── music_disc_musicdiscname2.png
                └── fragment_musicdiscname2.png`}</code
		></pre>

	<p>
		Finally, zip the contents of the resource pack directory (not the directory itself) and add it
		to your Minecraft server through <code>server.properties</code> (or
		<code>resource-pack-url</code> in the plugin config), or place it at
		<code>plugins/JukeboxExtendedReborn/resource-pack.zip</code> when using the built-in resource pack
		host.
	</p>
</DocsArticle>
