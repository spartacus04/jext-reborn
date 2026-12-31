<script lang="ts">
	import DocsArticle from '$lib/components/docs/DocsArticle.svelte';
</script>

<DocsArticle title="BULK IMPORT">
	<h2 class="text-4xl mb-4">Bulk Import</h2>

	<p>
		Bulk importing lets you import multiple custom music discs at once from a CSV index file. It is
		available in the desktop app, and is useful for server owners who want to add a large number of
		custom music discs to their resource pack. Disc data is imported from a CSV file, which can be
		created using a spreadsheet program like Microsoft Excel or Google Sheets.
	</p>

	<p>
		Each CSV row must contain the following six columns, in this exact order (there is no header
		row):
	</p>
	<ul class="list-disc list-inside mt-4">
		<li>
			Contents: The absolute file path to the audio or <code>.nbs</code> file. Supported audio
			extensions are <code>.mp3</code>, <code>.wav</code>, <code>.ogg</code>, <code>.aac</code>, and
			<code>.flac</code>.
		</li>
		<li>
			Name (optional): The title of the custom music disc. If blank, the title is read from the file
			name or NBS metadata.
		</li>
		<li>Author (optional): The author of the custom music disc.</li>
		<li>Description (optional): A description of the custom music disc.</li>
		<li>Disc Texture Path (optional): The absolute file path to the disc texture image.</li>
		<li>Fragment Texture Path (optional): The absolute file path to the fragment texture image.</li>
	</ul>

	<p class="mt-4">
		Even though the name, author, description, disc texture path, and fragment texture path are
		optional, the columns must still be present on every row. Blank values between commas are
		allowed. Rows whose audio file path does not exist are skipped, and the optional values only
		override the automatically detected metadata or textures when non-blank.
	</p>

	<h2 class="text-2xl my-4">CSV File standard</h2>

	<p>
		The CSV file uses commas to separate fields. Do not include commas inside field values; the
		importer currently splits each row at every comma, so quoting a field does not prevent commas
		from breaking the row. Each disc should be on its own line.
	</p>

	<p class="mt-4">Here are examples of CSV rows:</p>

	<div class="w-full overflow-x-auto">
		<pre class="docs-pre"><code class="language-csv overflow-x-auto"
				>C:\Users\user\Documents\audio1.nbs,Disc 1,Author 1,Description 1,C:\Users\user\Documents\disc1.png,C:\Users\user\Documents\fragment1.png
C:\Users\user\Documents\audio2.mp3,Disc 2,Author 2,Description 2,C:\Users\user\Documents\disc2.png,C:\Users\user\Documents\fragment2.png
C:\Users\user\Documents\audio3.mp3,,,Description 3,,</code
			></pre>
	</div>
</DocsArticle>
